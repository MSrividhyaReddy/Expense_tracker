import java.util.List;

public class TestDAO {
    public static void main(String[] args) {
        ExpenseDAO dao = new ExpenseDAO();

        // Add an expense
        dao.addExpense(new Expense("2025-09-27", "Travel", 120.0, "Taxi"));

        // Fetch all expenses
        List<Expense> list = dao.getAllExpenses();
        for (Expense e : list) {
            System.out.println(e.getDate() + " | " + e.getCategory() + " | " + e.getAmount() + " | " + e.getDescription());
        }
    }
}
