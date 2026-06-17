package com.healthyfood.views;

import com.healthyfood.controllers.AppController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class CardView {
    private AppController controller;

    public CardView(AppController controller) {
        this.controller = controller;
    }

    public void show() {

        Stage stage = new Stage();
        stage.setTitle("Моя карта");

        VBox layout = new VBox(10);
        layout.setPadding(new Insets(20));

        Label titleLabel = new Label("💳 Моя виртуальная карта");
        titleLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        Label cardNumberLabel = new Label("Номер: 1234 5678 9012 3456");
        Label holderLabel = new Label("Держатель: " + controller.getCurrentUser().getUsername());
        Label balanceLabel = new Label("💰 Баланс: " + controller.getCardBalance() + " ₽");
        balanceLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #2E7D32;");

        Label topUpLabel = new Label("Пополнить карту:");
        topUpLabel.setStyle("-fx-font-weight: bold;");

        TextField amountField = new TextField();
        amountField.setPromptText("Введите сумму");

        Button topUpButton = new Button("Пополнить");
        topUpButton.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;");
        topUpButton.setOnAction(e -> {
            try {
                double amount = Double.parseDouble(amountField.getText());
                if (amount > 0) {
                    controller.topUpCard(amount);
                    balanceLabel.setText("💰 Баланс: " + controller.getCardBalance() + " ₽");
                    new Alert(Alert.AlertType.INFORMATION, "✅ Карта пополнена на " + amount + " ₽").showAndWait();
                    amountField.clear();
                }
            } catch (NumberFormatException ex) {
                new Alert(Alert.AlertType.ERROR, "Введите корректное число!").showAndWait();
            }
        });

        // Быстрые суммы
        HBox quickAmounts = new HBox(10);
        quickAmounts.setAlignment(Pos.CENTER);
        for (int amount : new int[]{100, 500, 1000, 5000}) {
            Button quickButton = new Button(amount + " ₽");
            quickButton.setOnAction(e -> amountField.setText(String.valueOf(amount)));
            quickAmounts.getChildren().add(quickButton);
        }

        layout.getChildren().addAll(
                titleLabel,
                cardNumberLabel,
                holderLabel,
                balanceLabel,
                new Separator(),
                topUpLabel,
                amountField,
                quickAmounts,
                topUpButton
        );

        Scene scene = new Scene(layout, 400, 450);
        stage.setMaximized(true);
        stage.setScene(scene);
        stage.show();
    }
}