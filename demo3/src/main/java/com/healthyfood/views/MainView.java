package com.healthyfood.views;

import com.healthyfood.controllers.AppController;
import com.healthyfood.models.Product;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class MainView {
    private AppController controller;
    private BorderPane root;
    private VBox productList;
    private Stage stage;
    private Button cartButton;

    public MainView(AppController controller) {
        this.controller = controller;
    }

    public void show(Stage stage) {
        this.stage = stage;
        root = new BorderPane();
        root.setStyle("-fx-background-color: #f5f5f5;");

        root.setTop(createTopBar());

        productList = new VBox(15);
        productList.setPadding(new Insets(20));
        ScrollPane scrollPane = new ScrollPane(productList);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background: #f5f5f5; -fx-background-color: #f5f5f5;");
        root.setCenter(scrollPane);

        loadProducts();

        Scene scene = new Scene(root, 1200, 800);
        stage.setScene(scene);
        stage.setTitle("🍏 Здоровое Питание");
        stage.setMaximized(true);
        stage.show();
    }

    private HBox createTopBar() {
        HBox topBar = new HBox(15);
        topBar.setPadding(new Insets(15, 20, 15, 20));
        topBar.setStyle("-fx-background-color: white; -fx-border-color: #e0e0e0; -fx-border-width: 0 0 1 0;");
        topBar.setAlignment(Pos.CENTER_LEFT);

        Label titleLabel = new Label("🍏 Здоровое Питание");
        titleLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #2E7D32;");

        Label welcomeLabel = new Label("👋 " + controller.getCurrentUser().getUsername());
        welcomeLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");

        Region spacer1 = new Region();
        HBox.setHgrow(spacer1, Priority.ALWAYS);

        cartButton = new Button("🛒 Корзина (0)");
        cartButton.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-size: 14px; -fx-padding: 8 16;");
        cartButton.setOnAction(e -> {
            CartView cartView = new CartView(controller, stage);
            cartView.show();
        });

        Button favButton = new Button("❤ Избранное");
        favButton.setStyle("-fx-font-size: 14px; -fx-padding: 8 16;");
        favButton.setOnAction(e -> {
            FavoriteView favView = new FavoriteView(controller);
            favView.show(stage);
        });

        Button cardButton = new Button("💳 Карта");
        cardButton.setStyle("-fx-font-size: 14px; -fx-padding: 8 16;");
        cardButton.setOnAction(e -> {
            CardView cardView = new CardView(controller);
            cardView.show();
        });

        Button logoutButton = new Button("🚪 Выйти");
        logoutButton.setStyle("-fx-text-fill: #d32f2f; -fx-font-size: 14px; -fx-padding: 8 16;");
        logoutButton.setOnAction(e -> {
            controller.logout();
            LoginView loginView = new LoginView(controller, () -> {
                MainView mainView = new MainView(controller);
                mainView.show(stage);
            });
            loginView.show(stage);
        });

        topBar.getChildren().addAll(titleLabel, spacer1, welcomeLabel, cartButton, favButton, cardButton, logoutButton);
        return topBar;
    }

    private void loadProducts() {
        productList.getChildren().clear();

        String currentCategory = "";
        for (Product product : controller.getAllProducts()) {
            if (!product.getCategory().equals(currentCategory)) {
                currentCategory = product.getCategory();
                Label categoryLabel = new Label("📂 " + currentCategory);
                categoryLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #2E7D32; -fx-padding: 15 0 10 0;");
                productList.getChildren().add(categoryLabel);
            }

            VBox card = createProductCard(product);
            productList.getChildren().add(card);
        }
        updateCartButton();
    }

    private VBox createProductCard(Product product) {
        VBox card = new VBox(8);
        card.setPadding(new Insets(15));
        card.setStyle("-fx-border-color: #e0e0e0; -fx-border-radius: 10px; " +
                "-fx-background-color: white; -fx-background-radius: 10px;");

        HBox contentBox = new HBox(15);
        contentBox.setAlignment(Pos.CENTER_LEFT);

        VBox imageContainer = new VBox();
        imageContainer.setAlignment(Pos.CENTER);
        imageContainer.setMinWidth(100);
        imageContainer.setMinHeight(100);
        imageContainer.setStyle("-fx-background-color: #e0e0e0; -fx-border-radius: 5px; -fx-background-radius: 5px;");

        ImageView imageView = new ImageView();
        imageView.setFitWidth(100);
        imageView.setFitHeight(100);
        imageView.setPreserveRatio(true);

        try {
            String imagePath = product.getImagePath();
            Image image = new Image(imagePath, true);
            imageView.setImage(image);
            imageContainer.getChildren().add(imageView);
        } catch (Exception e) {
            Label placeholder = new Label("🖼️\nНет фото");
            placeholder.setStyle("-fx-text-fill: #999; -fx-font-size: 12px;");
            placeholder.setAlignment(Pos.CENTER);
            imageContainer.getChildren().add(placeholder);
        }

        VBox infoBox = new VBox(5);
        infoBox.setAlignment(Pos.CENTER_LEFT);
        HBox.setHgrow(infoBox, Priority.ALWAYS);

        Label nameLabel = new Label(product.getName());
        nameLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        Label descLabel = new Label(product.getDescription());
        descLabel.setStyle("-fx-text-fill: #666; -fx-font-size: 14px;");
        descLabel.setWrapText(true);

        HBox ratingPriceBox = new HBox(20);
        ratingPriceBox.setAlignment(Pos.CENTER_LEFT);

        Label ratingLabel = new Label("⭐ " + String.format("%.1f", product.getRating()));
        ratingLabel.setStyle("-fx-text-fill: #f9a825; -fx-font-size: 14px;");

        Label priceLabel = new Label(String.format("%.2f ₽", product.getPrice()));
        priceLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #2E7D32;");

        ratingPriceBox.getChildren().addAll(ratingLabel, priceLabel);
        infoBox.getChildren().addAll(nameLabel, descLabel, ratingPriceBox);

        VBox buttonBox = new VBox(8);
        buttonBox.setAlignment(Pos.CENTER_RIGHT);

        Button viewButton = new Button("📖 Подробнее");
        viewButton.setPrefWidth(140);
        viewButton.setOnAction(e -> {
            ProductCardView cardView = new ProductCardView(controller, product);
            cardView.show();
        });

        Button addButton = new Button("➕ В корзину");
        addButton.setPrefWidth(140);
        addButton.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;");
        addButton.setOnAction(e -> {
            controller.addToCart(product, 1);
            Alert alert = new Alert(Alert.AlertType.INFORMATION, "✅ " + product.getName() + " добавлен!");
            alert.showAndWait();
            updateCartButton();
        });

        Button favBtn = new Button(controller.isFavorite(product.getId()) ? "❤" : "🤍");
        favBtn.setPrefWidth(140);
        favBtn.setStyle("-fx-font-size: 18px;");
        favBtn.setOnAction(e -> {
            boolean isFav = controller.toggleFavorite(product.getId());
            favBtn.setText(isFav ? "❤" : "🤍");
        });

        buttonBox.getChildren().addAll(viewButton, addButton, favBtn);

        contentBox.getChildren().addAll(imageContainer, infoBox, buttonBox);
        card.getChildren().add(contentBox);
        return card;
    }

    private void updateCartButton() {
        if (cartButton != null) {
            int count = controller.getCart().getItems().size();
            cartButton.setText("🛒 Корзина (" + count + ")");
        }
    }
}