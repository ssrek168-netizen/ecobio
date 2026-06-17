package com.healthyfood.views;

import com.healthyfood.controllers.AppController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LoginView {
    private AppController controller;
    private Runnable onLoginSuccess;

    public LoginView(AppController controller, Runnable onLoginSuccess) {
        this.controller = controller;
        this.onLoginSuccess = onLoginSuccess;
    }

    public void show(Stage stage) {
        Label titleLabel = new Label("🍏 Здоровое Питание");
        titleLabel.setStyle("-fx-font-size: 32px; -fx-font-weight: bold; -fx-text-fill: #2E7D32;");

        Label subtitleLabel = new Label("Вход в аккаунт");
        subtitleLabel.setStyle("-fx-font-size: 18px;");

        TextField usernameField = new TextField();
        usernameField.setPromptText("Имя пользователя");
        usernameField.setPrefWidth(300);

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Пароль");
        passwordField.setPrefWidth(300);

        Button loginButton = new Button("Войти");
        loginButton.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-size: 16px; -fx-padding: 12 30;");
        loginButton.setPrefWidth(300);
        loginButton.setOnAction(e -> {
            if (controller.login(usernameField.getText(), passwordField.getText())) {
                Alert alert = new Alert(Alert.AlertType.INFORMATION,
                        "Добро пожаловать, " + usernameField.getText() + "! 👋");
                alert.showAndWait();
                onLoginSuccess.run();
            } else {
                Alert alert = new Alert(Alert.AlertType.ERROR,
                        "❌ Неверное имя или пароль!\n\nПодсказка: admin / admin123");
                alert.showAndWait();
            }
        });

        Hyperlink registerLink = new Hyperlink("Нет аккаунта? Зарегистрируйтесь");
        registerLink.setOnAction(e -> {
            RegisterView registerView = new RegisterView(controller);
            registerView.show(stage);
        });

        VBox layout = new VBox(15);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(40));
        layout.setStyle("-fx-background-color: #f5f5f5;");
        layout.getChildren().addAll(
                titleLabel, subtitleLabel,
                new Separator(),
                usernameField, passwordField,
                loginButton,
                registerLink
        );

        Scene scene = new Scene(layout, 800, 600);
        stage.setScene(scene);
        stage.setTitle("Вход - Здоровое Питание");
        stage.setMaximized(true);
        stage.show();
    }
}