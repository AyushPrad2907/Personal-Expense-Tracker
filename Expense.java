import java.time.LocalDate;

public class Expense {
    private double amount;
    private String category;
    private String description;
    private LocalDate date;

    // Constructor when creating a new entry (date = today)
    public Expense(double amount, String category, String description) {
        this.amount = amount;
        this.category = category;
        this.description = description;
        this.date = LocalDate.now();
    }

    // Constructor when loading from file with explicit date
    public Expense(double amount, String category, String description, LocalDate date) {
        this.amount = amount;
        this.category = category;
        this.description = description;
        this.date = date;
    }

    public double getAmount() { return amount; }
    public String getCategory() { return category; }
    public String getDescription() { return description; }
    public LocalDate getDate() { return date; }

    public String toDataString() {
        // format used for saving: date,TYPE,amount,category,description
        // TYPE helps differentiate income / expense when reading
        return date.toString() + ",EXPENSE," + amount + "," + escapeCommas(category) + "," + escapeCommas(description);
    }

    protected String escapeCommas(String s) {
        return s.replace(",", ";"); // simple replacement to avoid CSV conflicts
    }

    public void display() {
        System.out.println(date + " | " + category + " | ₹" + amount + " | " + description);
    }
}