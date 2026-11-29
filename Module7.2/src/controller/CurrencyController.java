
package controller;

import dao.CurrencyDao;
import java.sql.SQLException;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class CurrencyController {

    @FXML private TextField amountField;
    @FXML private ComboBox<String> fromBox;
    @FXML private ComboBox<String> toBox;
    @FXML private Label resultLabel;

    private final CurrencyDao dao = new CurrencyDao();

    @FXML
    public void initialize() {
        fromBox.getItems().addAll(
                "USD", "EUR", "GBP", "JPY", "CHF",
                "AUD", "CAD", "SEK", "NOK"
        );

        toBox.getItems().addAll(
                "USD", "EUR", "GBP", "JPY", "CHF",
                "AUD", "CAD", "SEK", "NOK"
        );
    }

    @FXML
    private void onConvertClicked() {
        try {
            String fromAbbreviation = fromBox.getValue();
            String toAbbreviation = toBox.getValue();

            double amount = Double.parseDouble(amountField.getText());

            if (amount < 0) {
                resultLabel.setText("Please enter a positive amount.");
                return;
            }

            double fromRate = dao.getExchangeRate(fromAbbreviation);
            double toRate = dao.getExchangeRate(toAbbreviation);

            double result = amount * toRate / fromRate;

            resultLabel.setText(String.format("%.2f", result));

        } catch (SQLException e) {
            resultLabel.setText(
                    "Error: Could not read exchange rates from database."
            );

        } catch (Exception e) {
            resultLabel.setText(
                    "Please choose both currencies and enter a valid amount."
            );
        }
    }
}
