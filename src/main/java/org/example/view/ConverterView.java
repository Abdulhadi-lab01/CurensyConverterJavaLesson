package org.example.view;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.FlowPane;
import javafx.stage.*;

public class ConverterView extends Application {

    public void start(Stage stage) {
        Label text = new Label("Lets convert some Euro to  Usd!");
        Button button = new Button("Convert!");
        TextField inputField = new TextField();
        inputField.setPromptText("Enter amount here...");
        Label resultLabel = new Label();

        FlowPane componentGroup = new FlowPane();
        componentGroup.getChildren().add(resultLabel);

        componentGroup.getChildren().add(inputField);
        componentGroup.getChildren().add(text);
        componentGroup.getChildren().add(button);
        button.setOnAction(e -> {
            try {
                double euro = Double.parseDouble(inputField.getText());

                double rate = 1.1; // EUR → USD
                double usd = euro * rate;

                resultLabel.setText("USD: " + String.format("%.2f", usd));

            } catch (NumberFormatException ex) {
                resultLabel.setText("Please enter a valid number!");
            }
        });
        Stage window = new Stage();

        Scene scene = new Scene(componentGroup, 400, 200);

        scene.getStylesheets().add(
                getClass().getResource("/style.css").toExternalForm()
        );


        stage.setTitle("Currency Converter");
        stage.setScene(scene);
        stage.show();
    }


}
