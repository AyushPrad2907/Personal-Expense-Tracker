public class CategoryExpense extends Expense {
    private String categoryType;

    public CategoryExpense(double amount, String category, String description, String categoryType) {
        super(amount, category, description);
        this.categoryType = categoryType;
    }

    // loading constructor with date
    public CategoryExpense(double amount, String category, String description, String categoryType, java.time.LocalDate date) {
        super(amount, category, description, date);
        this.categoryType = categoryType;
    }

    @Override
    public void display() {
        System.out.println(getDate() + " | " + categoryType + " | ₹" + getAmount() + " | " + getDescription());
    }
}