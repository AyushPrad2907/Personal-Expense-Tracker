import java.util.List;

public class MonthlyReport extends ReportGenerator {
    @Override
    public void generateReport(List<Expense> entries) {
        double total = 0;
        System.out.println("\n===== MONTHLY REPORT =====");
        if (entries.isEmpty()) {
            System.out.println("No transactions to show.");
        } else {
            for (Expense e : entries) {
                e.display();
                total += e.getAmount();
            }
            System.out.println("--------------------------");
            System.out.println("Total Expenses: ₹" + total);
        }
    }
}