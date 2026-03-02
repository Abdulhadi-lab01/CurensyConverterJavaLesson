package org.example.view;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import org.example.controller.CurrencyController;
import org.example.model.Currency;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ConverterView extends Application {

    private CurrencyController controller = new CurrencyController();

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
        Button addCurrencyButton = new Button("Add currency");

        HBox buttonsBar = new HBox(10, convertButton, addCurrencyButton);

        VBox root = new VBox(10);
        root.setPadding(new Insets(10));
        root.getChildren().addAll(title, instruction, inputField, fromLabel, fromButtons, toLabel, toButtons, buttonsBar, resultLabel);

        Scene scene = new Scene(root, 700, 350);
        java.net.URL cssUrl = getClass().getResource("/style.css");
        if (cssUrl != null) {
            scene.getStylesheets().add(cssUrl.toExternalForm());
        }

        stage.setTitle("Currency Converter");
        stage.setScene(scene);
        stage.show();

        // We'll track selected currencies using their abbreviation
        final String[] selectedFrom = new String[1];
        final String[] selectedTo = new String[1];

        // Keep buttons so we can style selected ones
        Map<String, Button> fromBtnMap = new HashMap<>();
        Map<String, Button> toBtnMap = new HashMap<>();

        // Helper to load currencies into the button panes
        Runnable reloadButtons = () -> {
            fromButtons.getChildren().clear();
            toButtons.getChildren().clear();
            fromBtnMap.clear();
            toBtnMap.clear();
            try {
                List<Currency> currencies = controller.getAllCurrencies();
                for (Currency c : currencies) {
                    String abbr = c.getAbbreviation();

                    Button fb = new Button(abbr);
                    fb.setOnAction(e -> {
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
            }
        };

        reloadButtons.run();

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

        addCurrencyButton.setOnAction(e -> {
            // Open a modal window to add a currency
            Stage newStage = new Stage();
            newStage.initOwner(stage);
            newStage.initModality(Modality.APPLICATION_MODAL);
            VBox v = new VBox(10);
            v.setPadding(new Insets(10));
            TextField abbrField = new TextField();
            abbrField.setPromptText("Abbreviation (e.g. EUR)");
            TextField nameField = new TextField();
            nameField.setPromptText("Name (e.g. Euro)");
            TextField rateField = new TextField();
            rateField.setPromptText("Rate to USD (numeric)");
            Label addResult = new Label();
            Button saveBtn = new Button("Save");
            Button cancelBtn = new Button("Cancel");
            HBox hb = new HBox(10, saveBtn, cancelBtn);
            v.getChildren().addAll(new Label("Add new currency"), abbrField, nameField, rateField, hb, addResult);

            Scene s = new Scene(v, 350, 250);
            newStage.setScene(s);

            saveBtn.setOnAction(ev -> {
                try {
                    String abbr = abbrField.getText().trim().toUpperCase();
                    String name = nameField.getText().trim();
                    double rate = Double.parseDouble(rateField.getText().trim());
                    controller.insertCurrency(abbr, name, rate);
                    newStage.close();
                } catch (NumberFormatException ex) {
                    addResult.setText("Please enter a numeric rate.");
                } catch (Exception ex) {
                    addResult.setText("Failed to insert currency: " + ex.getMessage());
                }
            });
            cancelBtn.setOnAction(ev -> newStage.close());

            newStage.showAndWait();
            // After the modal closes, refresh the buttons (so new currency appears)
            reloadButtons.run();
        });
    }

}
