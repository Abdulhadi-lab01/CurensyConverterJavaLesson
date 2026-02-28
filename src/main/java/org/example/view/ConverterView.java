package org.example.view;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.example.controller.CurrencyController;
import org.example.model.Currency;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ConverterView extends Application {

    public void start(Stage stage) {
        Label title = new Label("Currency Converter");
        Label instruction = new Label("Enter amount and choose source and target currencies by pressing the buttons:");

        TextField inputField = new TextField();
        inputField.setPromptText("Enter amount here...");
        Label resultLabel = new Label();

        // Containers for currency buttons
        Label fromLabel = new Label("From:");
        FlowPane fromButtons = new FlowPane();
        fromButtons.setHgap(5);
        Label toLabel = new Label("To:");
        FlowPane toButtons = new FlowPane();
        toButtons.setHgap(5);

        Button convertButton = new Button("Convert!");

        VBox root = new VBox(10);
        root.setPadding(new Insets(10));
        root.getChildren().addAll(title, instruction, inputField, fromLabel, fromButtons, toLabel, toButtons, convertButton, resultLabel);

        Scene scene = new Scene(root, 600, 300);
        scene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());

        stage.setTitle("Currency Converter");
        stage.setScene(scene);
        stage.show();

        CurrencyController controller = new CurrencyController();

        // We'll track selected currencies using their abbreviation
        final String[] selectedFrom = new String[1];
        final String[] selectedTo = new String[1];

        // Keep buttons so we can style selected ones
        Map<String, Button> fromBtnMap = new HashMap<>();
        Map<String, Button> toBtnMap = new HashMap<>();

        // Load currencies and create buttons dynamically
        try {
            List<Currency> currencies = controller.getAllCurrencies();
            for (Currency c : currencies) {
                String abbr = c.getAbbreviation();

                Button fb = new Button(abbr);
                fb.setOnAction(e -> {
                    // clear previous selection style
                    fromBtnMap.values().forEach(b -> b.getStyleClass().remove("selected-currency"));
                    fb.getStyleClass().add("selected-currency");
                    selectedFrom[0] = abbr;
                });
                fromButtons.getChildren().add(fb);
                fromBtnMap.put(abbr, fb);

                Button tb = new Button(abbr);
                tb.setOnAction(e -> {
                    toBtnMap.values().forEach(b -> b.getStyleClass().remove("selected-currency"));
                    tb.getStyleClass().add("selected-currency");
                    selectedTo[0] = abbr;
                });
                toButtons.getChildren().add(tb);
                toBtnMap.put(abbr, tb);
            }

            // Set sensible defaults if EUR and USD exist
            if (fromBtnMap.containsKey("EUR")) {
                fromBtnMap.get("EUR").getStyleClass().add("selected-currency");
                selectedFrom[0] = "EUR";
            } else if (!fromBtnMap.isEmpty()) {
                String first = fromBtnMap.keySet().iterator().next();
                fromBtnMap.get(first).getStyleClass().add("selected-currency");
                selectedFrom[0] = first;
            }
            if (toBtnMap.containsKey("USD")) {
                toBtnMap.get("USD").getStyleClass().add("selected-currency");
                selectedTo[0] = "USD";
            } else if (!toBtnMap.isEmpty()) {
                String first = toBtnMap.keySet().iterator().next();
                toBtnMap.get(first).getStyleClass().add("selected-currency");
                selectedTo[0] = first;
            }

        } catch (Exception ex) {
            resultLabel.setText("Failed to load currencies: " + ex.getMessage());
            return; // don't wire convert if currencies not loaded
        }

        convertButton.setOnAction(e -> {
            try {
                double amount = Double.parseDouble(inputField.getText());
                if (selectedFrom[0] == null || selectedTo[0] == null) {
                    resultLabel.setText("Please select both source and target currencies.");
                    return;
                }
                double converted = controller.convert(amount, selectedFrom[0], selectedTo[0]);
                resultLabel.setText(String.format("%s %.2f = %s %.2f", selectedFrom[0], amount, selectedTo[0], converted));
            } catch (NumberFormatException ex) {
                resultLabel.setText("Please enter a valid number!");
            } catch (Exception ex) {
                resultLabel.setText("Database error: " + ex.getMessage());
            }
        });
    }

}
