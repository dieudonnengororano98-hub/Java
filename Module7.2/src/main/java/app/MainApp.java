package app;

import dao.CurrencyDao;
import dao.TransactionDao;
import entity.Currency;
import entity.Transaction;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.List;

public class MainApp extends Application {

    private final CurrencyDao dao = new CurrencyDao();
    private final TransactionDao transactionDao = new TransactionDao();

    private final TextField amountField = new TextField();
    private final ComboBox<Currency> fromBox = new ComboBox<>();
    private final ComboBox<Currency> toBox = new ComboBox<>();
    private final Label resultLabel = new Label();
    private final Label errorLabel = new Label();

    @Override
    public void start(Stage stage) {
        amountField.setPromptText("Amount");
        errorLabel.setStyle("-fx-text-fill: red;");

        Button convertButton = new Button("Convert");
        convertButton.setOnAction(e -> convert());

        Button addButton = new Button("Add currency");
        addButton.setOnAction(e -> openAddCurrencyWindow());

        VBox root = new VBox(10, new Label("Amount"), amountField,
                new Label("From"), fromBox,
                new Label("To"), toBox,
                convertButton, resultLabel, addButton, errorLabel);
        root.setPadding(new Insets(15));

        loadCurrencies();

        stage.setTitle("Currency converter (JPA)");
        stage.setScene(new Scene(root, 320, 420));
        stage.show();
    }

    private void loadCurrencies() {
        try {
            List<Currency> currencies = dao.findAll();
            fromBox.getItems().setAll(currencies);
            toBox.getItems().setAll(currencies);
            if (!currencies.isEmpty()) {
                if (fromBox.getValue() == null) fromBox.setValue(currencies.get(0));
                if (toBox.getValue() == null) toBox.setValue(currencies.get(0));
            }
            errorLabel.setText("");
        } catch (Exception e) {
            errorLabel.setText("Could not load currencies from the database.");
        }
    }

    private void convert() {
        try {
            Currency from = fromBox.getValue();
            Currency to = toBox.getValue();
            if (from == null || to == null) {
                errorLabel.setText("Choose both currencies first.");
                return;
            }
            double amount = Double.parseDouble(amountField.getText().trim().replace(',', '.'));
            double result = amount / from.getRate() * to.getRate();
            resultLabel.setText(String.format("%.2f %s", result, to.getAbbreviation()));
            errorLabel.setText("");
            try {
                transactionDao.persist(new Transaction(amount, from, to));
            } catch (Exception e) {
                errorLabel.setText("Conversion done, but the transaction could not be saved.");
            }
        } catch (NumberFormatException e) {
            errorLabel.setText("Amount must be a number.");
        }
    }

    private void openAddCurrencyWindow() {
        Stage newStage = new Stage();

        TextField abbrField = new TextField();
        abbrField.setPromptText("Abbreviation (3 letters)");
        TextField nameField = new TextField();
        nameField.setPromptText("Name");
        TextField rateField = new TextField();
        rateField.setPromptText("Rate");
        Label messageLabel = new Label();
        messageLabel.setStyle("-fx-text-fill: red;");
        Button saveButton = new Button("Save");

        saveButton.setOnAction(e -> {
            String abbr = abbrField.getText().trim().toUpperCase();
            String name = nameField.getText().trim();
            if (abbr.length() != 3 || name.isEmpty()) {
                messageLabel.setText("Enter a 3-letter abbreviation and a name.");
                return;
            }
            try {
                double rate = Double.parseDouble(rateField.getText().trim().replace(',', '.'));
                dao.persist(new Currency(abbr, name, rate));
                newStage.close();
            } catch (NumberFormatException ex) {
                messageLabel.setText("Rate must be a number.");
            } catch (Exception ex) {
                messageLabel.setText("Could not save the currency (does it already exist?).");
            }
        });

        VBox box = new VBox(10, abbrField, nameField, rateField, saveButton, messageLabel);
        box.setPadding(new Insets(15));
        newStage.setScene(new Scene(box, 300, 250));
        newStage.setTitle("Add currency");

        newStage.showAndWait();
        loadCurrencies();
    }

    public static void main(String[] args) {
        launch(args);
    }
}