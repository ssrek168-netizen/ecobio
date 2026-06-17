package com.healthyfood.views;

import com.healthyfood.controllers.AppController;
import com.healthyfood.models.Product;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class ProductCardView {
    private AppController controller;
    private Product product;

    public ProductCardView(AppController controller, Product product) {
        this.controller = controller;
        this.product = product;
    }

    public void show() {
        Stage stage = new Stage();
        stage.setTitle(product.getName());

        VBox layout = new VBox(12);
        layout.setPadding(new Insets(25));
        layout.setStyle("-fx-background-color: #f5f5f5;");

        VBox imageContainer = new VBox();
        imageContainer.setAlignment(Pos.CENTER);
        imageContainer.setMinWidth(300);
        imageContainer.setMinHeight(300);
        imageContainer.setStyle("-fx-background-color: #e0e0e0; -fx-border-radius: 10px; -fx-background-radius: 10px;");

        ImageView imageView = new ImageView();
        imageView.setFitWidth(300);
        imageView.setFitHeight(300);
        imageView.setPreserveRatio(true);

        try {
            String imagePath = product.getImagePath();
            Image image = new Image(imagePath, true);
            imageView.setImage(image);
            imageContainer.getChildren().add(imageView);
        } catch (Exception e) {
            Label placeholder = new Label("🖼️\nНет фото");
            placeholder.setStyle("-fx-text-fill: #999; -fx-font-size: 16px;");
            placeholder.setAlignment(Pos.CENTER);
            imageContainer.getChildren().add(placeholder);
        }

        HBox imageBox = new HBox(imageContainer);
        imageBox.setAlignment(Pos.CENTER);

        Label nameLabel = new Label(product.getName());
        nameLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #1a237e;");

        Label priceLabel = new Label("💰 " + String.format("%.2f ₽", product.getPrice()));
        priceLabel.setStyle("-fx-font-size: 20px; -fx-text-fill: #2E7D32; -fx-font-weight: bold;");

        VBox infoBox = new VBox(5);
        infoBox.setPadding(new Insets(10));
        infoBox.setStyle("-fx-background-color: white; -fx-border-radius: 5px; -fx-background-radius: 5px;");

        Label categoryLabel = new Label("📂 Категория: " + product.getCategory());
        Label caloriesLabel = new Label("🔥 Калории: " + product.getCalories() + " ккал");
        Label ingredientsLabel = new Label("🧪 Состав: " + product.getIngredients());
        ingredientsLabel.setWrapText(true);
        Label descLabel = new Label("📝 " + product.getDescription());
        descLabel.setWrapText(true);
        Label ratingLabel = new Label("⭐ " + String.format("%.1f", product.getRating()) +
                " (" + product.getReviews().size() + " отзывов)");

        infoBox.getChildren().addAll(
                categoryLabel, caloriesLabel, ingredientsLabel, descLabel, ratingLabel
        );

        HBox buttonBox = new HBox(10);
        buttonBox.setAlignment(Pos.CENTER);

        Button addButton = new Button("🛒 Добавить в корзину");
        addButton.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-size: 16px; -fx-padding: 12 30;");
        addButton.setOnAction(e -> {
            controller.addToCart(product, 1);
            Alert alert = new Alert(Alert.AlertType.INFORMATION, "✅ Товар добавлен в корзину!");
            alert.showAndWait();
        });

        Button favButton = new Button(controller.isFavorite(product.getId()) ? "❤ В избранном" : "🤍 В избранное");
        favButton.setStyle("-fx-font-size: 16px; -fx-padding: 12 30;");
        favButton.setOnAction(e -> {
            boolean isFav = controller.toggleFavorite(product.getId());
            favButton.setText(isFav ? "❤ В избранном" : "🤍 В избранное");
        });

        buttonBox.getChildren().addAll(addButton, favButton);

        Label reviewsTitle = new Label("💬 Отзывы");
        reviewsTitle.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-padding: 10 0 0 0;");

        VBox reviewsBox = new VBox(5);
        reviewsBox.setPadding(new Insets(10));
        reviewsBox.setStyle("-fx-background-color: white; -fx-border-radius: 5px; -fx-background-radius: 5px;");
        reviewsBox.setMaxHeight(200);
        ScrollPane reviewsScroll = new ScrollPane(reviewsBox);
        reviewsScroll.setFitToWidth(true);
        reviewsScroll.setMaxHeight(200);

        if (product.getReviews().isEmpty()) {
            reviewsBox.getChildren().add(new Label("Пока нет отзывов. Будьте первым!"));
        } else {
            for (Product.Review review : product.getReviews()) {
                VBox reviewCard = new VBox(3);
                reviewCard.setPadding(new Insets(8));
                reviewCard.setStyle("-fx-border-color: #e0e0e0; -fx-border-radius: 3px; -fx-background-color: #fafafa;");

                Label reviewUserLabel = new Label(review.getUsername() + " ⭐" + review.getRating() + "/5");
                reviewUserLabel.setStyle("-fx-font-weight: bold;");
                Label reviewCommentLabel = new Label(review.getComment());
                reviewCommentLabel.setWrapText(true);

                reviewCard.getChildren().addAll(reviewUserLabel, reviewCommentLabel);
                reviewsBox.getChildren().add(reviewCard);
            }
        }

        Label addReviewLabel = new Label("✏️ Оставить отзыв");
        addReviewLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 16px; -fx-padding: 10 0 0 0;");

        HBox ratingBox = new HBox(10);
        ratingBox.setAlignment(Pos.CENTER_LEFT);
        ComboBox<Integer> ratingCombo = new ComboBox<>();
        ratingCombo.getItems().addAll(1, 2, 3, 4, 5);
        ratingCombo.setValue(5);
        ratingBox.getChildren().addAll(new Label("Оценка:"), ratingCombo);

        TextArea commentArea = new TextArea();
        commentArea.setPromptText("Ваш комментарий...");
        commentArea.setPrefRowCount(3);

        Button submitButton = new Button("Отправить отзыв");
        submitButton.setStyle("-fx-background-color: #1976D2; -fx-text-fill: white; -fx-font-size: 14px; -fx-padding: 10 20;");
        submitButton.setOnAction(e -> {
            String comment = commentArea.getText();
            if (comment.isEmpty()) {
                new Alert(Alert.AlertType.WARNING, "Напишите комментарий!").showAndWait();
                return;
            }
            if (controller.addReview(product.getId(),
                    controller.getCurrentUser().getUsername(),
                    ratingCombo.getValue(), comment)) {
                new Alert(Alert.AlertType.INFORMATION, "✅ Спасибо за отзыв!").showAndWait();
                stage.close();
                Product updated = controller.getProductById(product.getId());
                new ProductCardView(controller, updated).show();
            }
        });

        VBox reviewInput = new VBox(5);
        reviewInput.getChildren().addAll(ratingBox, commentArea, submitButton);

        ScrollPane scrollPane = new ScrollPane(layout);
        scrollPane.setFitToWidth(true);
        scrollPane.setPrefHeight(800);

        layout.getChildren().addAll(
                imageBox, nameLabel, priceLabel, infoBox, buttonBox,
                new Separator(), reviewsTitle, reviewsScroll,
                new Separator(), addReviewLabel, reviewInput
        );

        Scene scene = new Scene(scrollPane, 800, 900);
        stage.setScene(scene);
        stage.setMaximized(true);
        stage.show();
    }
}