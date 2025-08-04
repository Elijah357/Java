package org.example.currencyexchange;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import org.apache.hc.client5.http.classic.methods.HttpGet;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.CloseableHttpResponse;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.http.ParseException;
import org.apache.hc.core5.http.io.entity.EntityUtils;
import org.json.JSONObject;

import java.io.IOException;


public class CurrencyExchangeController {

    @FXML
    private ComboBox<String> fromCurrency;

    @FXML
    private TextField fromAmount;

    @FXML
    private ComboBox<String> toCurrency;

    @FXML
    private TextField toAmount;

    @FXML
    private Button act;

    private static final String API_KEY = "a1ddf3fed51bae84a9be6b8b";
    private static final String API_URL = "https://v6.exchangerate-api.com/v6/" + API_KEY + "/latest/";


    @FXML
    public void initialize() {
        fromCurrency.getItems().addAll("USD", "EUR", "GBP","AED","AFN","ALL","AMD","ANG","AOA","AZN","BAM","NGN","KWD");
        toCurrency.getItems().addAll("USD", "EUR", "GBP","AED","AFN","ALL","AMD","ANG","AOA","AZN","BAM","NGN","KWD");
    }

    @FXML
    public void handleConvert() {
        try {
            String from = fromCurrency.getValue();
            String to = toCurrency.getValue();
            double amount = Double.parseDouble(fromAmount.getText());

            // Fetch exchange rate
            double exchangeRate = getExchangeRate(from, to);
            if (exchangeRate != -1) {
                double result = amount * exchangeRate;
                toAmount.setText(String.format("%.2f", result));
            } else {
                showAlert("Error", "Could not retrieve exchange rate.");
            }
        } catch (NumberFormatException e) {
            showAlert("Invalid input", "Please enter a valid number for the amount.");
        }
    }

    private double getExchangeRate(String from, String to) {
        String url = API_URL + from;
        try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
            HttpGet request = new HttpGet(url);
            try (CloseableHttpResponse response = httpClient.execute(request)) {
                String json = EntityUtils.toString(response.getEntity());
                JSONObject jsonObject = new JSONObject(json);
                JSONObject rates = jsonObject.getJSONObject("conversion_rates");
                return rates.getDouble(to);
            } catch (ParseException e) {
                throw new RuntimeException(e);
            }
        } catch (IOException | org.json.JSONException e) {
            e.printStackTrace();
            showAlert("Error", "Failed to fetch exchange rate.");
            return -1;
        }
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }


}
