import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.collections.*;
import javafx.geometry.Insets;

public class ExpenseTrackerApp extends Application {

    private ExpenseDAO dao = new ExpenseDAO();
    private TableView<Expense> table = new TableView<>();

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Expense Tracker");

        // --- Form to Add Expense ---
        TextField dateField = new TextField();
        dateField.setPromptText("YYYY-MM-DD");

        TextField categoryField = new TextField();
        categoryField.setPromptText("Category");

        TextField amountField = new TextField();
        amountField.setPromptText("Amount");

        TextField descField = new TextField();
        descField.setPromptText("Description");

        Button addBtn = new Button("Add Expense");
        addBtn.setOnAction(e -> {
            try {
                String date = dateField.getText();
                String category = categoryField.getText();
                double amount = Double.parseDouble(amountField.getText());
                String desc = descField.getText();

                Expense exp = new Expense(date, category, amount, desc);
                dao.addExpense(exp);
                refreshTable();

                dateField.clear();
                categoryField.clear();
                amountField.clear();
                descField.clear();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        HBox form = new HBox(10, dateField, categoryField, amountField, descField, addBtn);
        form.setPadding(new Insets(10));

        // --- TableView to Display Expenses ---
        TableColumn<Expense, String> dateCol = new TableColumn<>("Date");
        dateCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getDate()));

        TableColumn<Expense, String> categoryCol = new TableColumn<>("Category");
        categoryCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getCategory()));

        TableColumn<Expense, String> amountCol = new TableColumn<>("Amount");
        amountCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(String.valueOf(data.getValue().getAmount())));

        TableColumn<Expense, String> descCol = new TableColumn<>("Description");
        descCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getDescription()));

        table.getColumns().addAll(dateCol, categoryCol, amountCol, descCol);
        refreshTable();

        VBox root = new VBox(10, form, table);
        root.setPadding(new Insets(10));

        Scene scene = new Scene(root, 800, 400);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void refreshTable() {
        table.setItems(FXCollections.observableArrayList(dao.getAllExpenses()));
    }
}
