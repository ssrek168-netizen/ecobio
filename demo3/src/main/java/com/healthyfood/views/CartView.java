package com.healthyfood.views;

import com.healthyfood.controllers.AppController;
import com.healthyfood.models.Cart;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class CartView {
    private AppController controller;
    private Stage parentStage;
    private Label totalLabel;

    public CartView(AppController controller, Stage parentStage) {
        this.controller = controller;
        this.parentStage = parentStage;
    }

    public void show() {
        Stage stage = new Stage();
        stage.setTitle("Корзина");

        VBox layout = new VBox(10);
        layout.setPadding(new Insets(20));

        Label titleLabel = new Label("🛒 Ваша корзина");
        titleLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        VBox itemsBox = new VBox(5);

        if (controller.isCartEmpty()) {
            itemsBox.getChildren().add(new Label("Корзина пуста"));
        } else {
            for (Cart.CartItem item : controller.getCart().getItems()) {
                HBox itemRow = new HBox(10);
                itemRow.setPadding(new Insets(5));
                itemRow.setStyle("-fx-border-color: #ddd; -fx-border-radius: 3px;");
                itemRow.setAlignment(Pos.CENTER_LEFT);

                Label nameLabel = new Label(item.getProduct().getName());
                nameLabel.setPrefWidth(200);

                Label priceLabel = new Label(item.getProduct().getPrice() + " ₽");

                Spinner<Integer> spinner = new Spinner<>(1, 99, item.getQuantity());
                spinner.valueProperty().addListener((obs, oldVal, newVal) -> {
                    controller.updateCartQuantity(item.getProduct().getId(), newVal);
                    updateTotal();
                });

                Button removeButton = new Button("✕");
                removeButton.setStyle("-fx-text-fill: red;");
                removeButton.setOnAction(e -> {
                    controller.removeFromCart(item.getProduct().getId());
                    stage.close();
                    show();
                });

                itemRow.getChildren().addAll(nameLabel, priceLabel, spinner, removeButton);
                itemsBox.getChildren().add(itemRow);
            }
        }

        totalLabel = new Label("Итого: " + controller.getCartTotal() + " ₽");
        totalLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #2E7D32;");

        HBox buttonBox = new HBox(10);
        Button clearButton = new Button("Очистить");
        clearButton.setOnAction(e -> {
            controller.clearCart();
            stage.close();
            show();
        });

        Button buyButton = new Button("💳 Оплатить");
        buyButton.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;");
        buyButton.setOnAction(e -> {
            if (controller.isCartEmpty()) {
                new Alert(Alert.AlertType.WARNING, "Корзина пуста!").showAndWait();
                return;
            }
            double total = controller.getCartTotal();
            if (controller.payFromCard(total)) {
                new Alert(Alert.AlertType.INFORMATION,
                        "✅ Покупка оплачена!\nСумма: " + total + " ₽\nОстаток: " +
                                controller.getCardBalance() + " ₽").showAndWait();
                controller.clearCart();
                stage.close();
                MainView mainView = new MainView(controller);
                mainView.show(parentStage);
            } else {
                new Alert(Alert.AlertType.ERROR,
                        "❌ Недостаточно средств!\nБаланс: " +
                                controller.getCardBalance() + " ₽").showAndWait();
            }
        });

        buttonBox.getChildren().addAll(clearButton, buyButton);
        layout.getChildren().addAll(titleLabel, itemsBox, totalLabel, buttonBox);

        Scene scene = new Scene(layout, 600, 400);
        stage.setMaximized(true);
        stage.setScene(scene);
        stage.show();
    }

    private void updateTotal() {
        if (totalLabel != null) {
            totalLabel.setText("Итого: " + controller.getCartTotal() + " ₽");
        }
    }
}