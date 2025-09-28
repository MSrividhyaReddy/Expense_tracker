import java.sql.*;

public class TestDB {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/expense_tracker";
        String user = "root";   // change to your MySQL username
        String password = "Amma@#6300"; // change to your MySQL password

        try (Connection con = DriverManager.getConnection(url, user, password)) {
            System.out.println("✅ Connected to database!");

            String sql = "INSERT INTO expenses (date, category, amount, description) VALUES ('2025-09-27','Food',250.50,'Lunch')";
            Statement st = con.createStatement();
            st.executeUpdate(sql);
            System.out.println("Expense added!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


