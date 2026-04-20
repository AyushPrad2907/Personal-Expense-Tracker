public class User {
    private String name;
    private double balance;
    private double budgetLimit;

    public User(String name) {
        this.name = name;
        this.balance = 0.0;
        this.budgetLimit = 0.0;
    }

    public String getName() { return name; }

    public void addIncomeToBalance(double income) {
        this.balance += income;
    }

    public void deductExpenseFromBalance(double expense) {
        this.balance -= expense;
    }

    public double getBalance() { return balance; }

    public void setBalance(double value) { this.balance = value; }

    public void setBudget(double limit) {
        this.budgetLimit = limit;
        System.out.println("💰 Budget limit set to ₹" + limit);
    }

    public double getBudget() { return budgetLimit; }
}