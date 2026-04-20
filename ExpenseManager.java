import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ExpenseManager {
    private User user;
    private List<Expense> expenses;   // expenses only
    private List<Expense> incomes;    // income entries stored as Expense with category "INCOME"
    private String username;

    public ExpenseManager(String username) {
        this.username = username;
        this.user = new User(username);
        this.expenses = new ArrayList<>();
        this.incomes = new ArrayList<>();
    }

    // Add income as a logged entry AND update balance
    public void addIncomeEntry(double amount, String description) {
        Expense inc = new Expense(amount, "INCOME", description);
        incomes.add(inc);
        user.addIncomeToBalance(amount);
        System.out.println("💸 Income added! New Balance: ₹" + user.getBalance());
    }

    public void addExpense(String category, double amount, String description) {
        Expense e = new CategoryExpense(amount, category, description, category);
        expenses.add(e);
        user.deductExpenseFromBalance(amount);
        System.out.println("🧾 Expense added successfully!");
        budgetCheckAndNotify();
    }

    // budget helper
    private void budgetCheckAndNotify() {
        double totalSpent = getTotalExpenses();
        double budget = user.getBudget();
        if (budget > 0) {
            double percentUsed = (totalSpent / budget) * 100.0;
            if (percentUsed >= 100.0) {
                System.out.println("🚨 ALERT: You've crossed your budget limit!");
            } else {
                System.out.printf("📊 You’ve used %.2f%% of your budget. ₹%.2f remaining.%n",
                        percentUsed, (budget - totalSpent));
            }
        }
    }

    public double getTotalExpenses() {
        double total = 0;
        for (Expense e : expenses) total += e.getAmount();
        return total;
    }

    public double getTotalIncomeRecords() {
        double total = 0;
        for (Expense e : incomes) total += e.getAmount();
        return total;
    }

    public void showSummary() {
        System.out.println("\n===== SUMMARY =====");
        System.out.println("User: " + user.getName());
        System.out.println("Balance: ₹" + user.getBalance());
        System.out.println("Budget Limit: ₹" + user.getBudget());
        System.out.println("\n--- Incomes ---");
        if (incomes.isEmpty()) System.out.println("None");
        else for (Expense inc : incomes) inc.display();

        System.out.println("\n--- Expenses ---");
        if (expenses.isEmpty()) System.out.println("None");
        else for (Expense e : expenses) e.display();

        double totalSpent = getTotalExpenses();
        double budget = user.getBudget();
        if (budget > 0) {
            double percentUsed = (totalSpent / budget) * 100.0;
            System.out.printf("\nBudget used: %.2f%% (₹%.2f used of ₹%.2f)%n", percentUsed, totalSpent, budget);
        }
    }

    public void generateReport() {
        ReportGenerator report = new MonthlyReport();
        report.generateReport(expenses);
    }

    // Save user data to file: format
    // first line: balance
    // second line: budgetLimit
    // then lines: date,TYPE,amount,category,description
    public void saveData() {
        File userDataFile = StoragePaths.getUserDataFile(username);
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(userDataFile))) {
            bw.write(Double.toString(user.getBalance()));
            bw.newLine();
            bw.write(Double.toString(user.getBudget()));
            bw.newLine();
            // save incomes
            for (Expense inc : incomes) {
                bw.write(inc.toDataString().replace("EXPENSE", "INCOME"));
                bw.newLine();
            }
            // save expenses
            for (Expense e : expenses) {
                bw.write(e.toDataString());
                bw.newLine();
            }
            System.out.println("📂 Data saved to " + userDataFile.getPath());
        } catch (IOException ex) {
            System.out.println("Error saving data: " + ex.getMessage());
        }
    }

    // Load user data if exists
    public void loadData() {
        File file = StoragePaths.getUserDataFile(username);
        if (!file.exists()) {
            System.out.println("No previous data found for user.");
            return;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            // line 1: balance
            if ((line = br.readLine()) != null) {
                try {
                    double bal = Double.parseDouble(line.trim());
                    user.setBalance(bal);
                } catch (NumberFormatException nfe) {
                    user.setBalance(0.0);
                }
            }
            // line 2: budget
            if ((line = br.readLine()) != null) {
                try {
                    double b = Double.parseDouble(line.trim());
                    user.setBudget(b);
                } catch (NumberFormatException nfe) {
                    user.setBudget(0.0);
                }
            }
            // remaining lines: entries
            while ((line = br.readLine()) != null) {
                // expected format: date,TYPE,amount,category,description
                String[] parts = line.split(",", 5);
                if (parts.length < 5) continue;
                LocalDate date = LocalDate.parse(parts[0]);
                String type = parts[1];
                double amount = Double.parseDouble(parts[2]);
                String category = parts[3].replace(";", ",");
                String description = parts[4].replace(";", ",");

                if ("INCOME".equalsIgnoreCase(type)) {
                    Expense inc = new Expense(amount, "INCOME", description, date);
                    incomes.add(inc);
                } else { // EXPENSE
                    CategoryExpense e = new CategoryExpense(amount, category, description, category, date);
                    expenses.add(e);
                }
            }
            System.out.println("📂 Data loaded successfully for user: " + username);
        } catch (IOException e) {
            System.out.println("Error loading data: " + e.getMessage());
        }
    }

    // wrapper for setting budget
    public void setBudget(double limit) {
        user.setBudget(limit);
    }
}