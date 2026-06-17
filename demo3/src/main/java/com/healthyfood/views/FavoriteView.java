package com.healthyfood.views;

import com.healthyfood.controllers.AppController;
import com.healthyfood.models.Product;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class FavoriteView {
    private AppController controller;

    public FavoriteView(AppController controller) {
        this.controller = controller;
    }

    public void show(Stage parentStage) {
        Stage stage = new Stage();
        stage.setTitle("Избранное");

        VBox layout = new VBox(10);
        layout.setPadding(new Insets(20));

        Label titleLabel = new Label("❤ Избранные товары");
        titleLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        VBox itemsBox = new VBox(5);

        var favorites = controller.getFavorites();
        if (favorites.isEmpty()) {
            itemsBox.getChildren().add(new Label("Нет избранных товаров"));
        } else {
            for (int productId : favorites) {
                Product product = controller.getProductById(productId);
                if (product != null) {
                    HBox itemRow = new HBox(10);
                    itemRow.setPadding(new Insets(5));
                    itemRow.setStyle("-fx-border-color: #ddd; -fx-border-radius: 3px;");
                    itemRow.setAlignment(Pos.CENTER_LEFT);

                    Label nameLabel = new Label(product.getName());
                    nameLabel.setPrefWidth(200);

                    Label priceLabel = new Label(product.getPrice() + " ₽");
                    priceLabel.setStyle("-fx-text-fill: #2E7D32;");

                    Button viewButton = new Button("Подробнее");
                    viewButton.setOnAction(e -> {
                        ProductCardView cardView = new ProductCardView(controller, product);
                        cardView.show();
                    });

                    Button removeButton = new Button("✕ Удалить");
                    removeButton.setStyle("-fx-text-fill: red;");
                    removeButton.setOnAction(e -> {
                        controller.toggleFavorite(productId);
                        stage.close();
                        show(parentStage);
                    });

                    itemRow.getChildren().addAll(nameLabel, priceLabel, viewButton, removeButton);
                    itemsBox.getChildren().add(itemRow);
                }
            }
        }

        layout.getChildren().addAll(titleLabel, itemsBox);

        Scene scene = new Scene(layout, 600, 400);
        stage.setMaximized(true);
        stage.setScene(scene);
        stage.show();
    }
}