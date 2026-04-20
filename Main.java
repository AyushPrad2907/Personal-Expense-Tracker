import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String username = "", password = "";
        boolean loggedIn = false;

        System.out.println("===== SMART EXPENSE TRACKER =====");
        System.out.println("1. Login");
        System.out.println("2. Register");
        System.out.print("Enter choice: ");
        int choice = 0;
        try {
            choice = Integer.parseInt(sc.nextLine());
        } catch (Exception e) {
            System.out.println("Invalid input. Exiting.");
            System.exit(0);
        }

        if (choice == 1) {
            System.out.print("Enter username: ");
            username = sc.nextLine().trim();
            System.out.print("Enter password: ");
            password = sc.nextLine().trim();
            if (AuthManager.validateUser(username, password)) {
                System.out.println("✅ Login successful!");
                loggedIn = true;
            } else {
                System.out.println("❌ Invalid credentials!");
                System.exit(0);
            }
        } else if (choice == 2) {
            System.out.print("Choose username: ");
            username = sc.nextLine().trim();
            System.out.print("Choose password: ");
            password = sc.nextLine().trim();
            if (AuthManager.registerUser(username, password)) {
                System.out.println("✅ Registration successful! Please restart to login.");
                System.exit(0);
            } else {
                System.out.println("❌ Registration failed.");
                System.exit(0);
            }
        } else {
            System.out.println("Invalid choice. Exiting.");
            System.exit(0);
        }

        if (loggedIn) {
            ExpenseManager manager = new ExpenseManager(username);
            manager.loadData(); // load from file if exists

            while (true) {
                System.out.println("\n===== Welcome, " + username + " =====");
                System.out.println("1. Add Income");
                System.out.println("2. Add Expense");
                System.out.println("3. Set Budget Limit");
                System.out.println("4. View Summary");
                System.out.println("5. Generate Monthly Report");
                System.out.println("6. Save & Exit");
                System.out.print("Enter your choice: ");
                int c = 0;
                try {
                    c = Integer.parseInt(sc.nextLine());
                } catch (Exception e) {
                    System.out.println("Invalid choice.");
                    continue;
                }

                switch (c) {
                    case 1:
                        try {
                            System.out.print("Enter income (amount): ");
                            double inc = Double.parseDouble(sc.nextLine());
                            System.out.print("Enter description (optional): ");
                            String idesc = sc.nextLine();
                            manager.addIncomeEntry(inc, idesc);
                        } catch (Exception e) {
                            System.out.println("Invalid amount.");
                        }
                        break;
                    case 2:
                        try {
                            System.out.print("Enter category (e.g., Food, Travel): ");
                            String cat = sc.nextLine();
                            System.out.print("Enter description: ");
                            String desc = sc.nextLine();
                            System.out.print("Enter amount: ");
                            double amt = Double.parseDouble(sc.nextLine());
                            manager.addExpense(cat, amt, desc);
                        } catch (Exception e) {
                            System.out.println("Invalid amount.");
                        }
                        break;
                    case 3:
                        try {
                            System.out.print("Enter your budget limit (numeric): ");
                            double limit = Double.parseDouble(sc.nextLine());
                            manager.setBudget(limit);
                        } catch (Exception e) {
                            System.out.println("Invalid number.");
                        }
                        break;
                    case 4:
                        manager.showSummary();
                        break;
                    case 5:
                        manager.generateReport();
                        break;
                    case 6:
                        manager.saveData();
                        System.out.println("💾 Data saved. Goodbye!");
                        System.exit(0);
                        break;
                    default:
                        System.out.println("Invalid choice!");
                }
            }
        }
        sc.close();
    }
}