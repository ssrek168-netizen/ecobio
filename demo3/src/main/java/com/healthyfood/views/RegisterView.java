package com.healthyfood.views;

import com.healthyfood.controllers.AppController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class RegisterView {
    private AppController controller;

    public RegisterView(AppController controller) {
        this.controller = controller;
    }

    private boolean isValidEmail(String email) {
        return email != null && email.contains("@") && email.contains(".");
    }

    public void show(Stage stage) {
        Label titleLabel = new Label("📝 Регистрация");
        titleLabel.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: #2E7D32;");

        TextField usernameField = new TextField();
        usernameField.setPromptText("Имя пользователя");
        usernameField.setPrefWidth(300);

        TextField emailField = new TextField();
        emailField.setPromptText("Email (example@mail.com)");
        emailField.setPrefWidth(300);

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Пароль (минимум 6 символов)");
        passwordField.setPrefWidth(300);

        PasswordField confirmField = new PasswordField();
        confirmField.setPromptText("Подтверждение пароля");
        confirmField.setPrefWidth(300);

        Button registerButton = new Button("Зарегистрироваться");
        registerButton.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-size: 16px; -fx-padding: 12 30;");
        registerButton.setPrefWidth(300);
        registerButton.setOnAction(e -> {
            String username = usernameField.getText();
            String email = emailField.getText();
            String password = passwordField.getText();
            String confirm = confirmField.getText();

            if (!isValidEmail(email)) {
                Alert alert = new Alert(Alert.AlertType.ERROR,
                        "❌ Введите корректный email!\nПример: user@mail.com");
                alert.showAndWait();
                return;
            }

            if (password.length() < 6) {
                Alert alert = new Alert(Alert.AlertType.ERROR,
                        "❌ Пароль должен содержать минимум 6 символов!");
                alert.showAndWait();
                return;
            }

            if (!password.equals(confirm)) {
                Alert alert = new Alert(Alert.AlertType.ERROR, "❌ Пароли не совпадают!");
                alert.showAndWait();
                return;
            }

            if (controller.register(username, password, email)) {
                Alert alert = new Alert(Alert.AlertType.INFORMATION, "✅ Регистрация успешна!");
                alert.showAndWait();

                LoginView loginView = new LoginView(controller, () -> {
                    MainView mainView = new MainView(controller);
                    mainView.show(stage);
                });
                loginView.show(stage);
            } else {
                Alert alert = new Alert(Alert.AlertType.ERROR,
                        "❌ Ошибка регистрации.\nВозможно, имя пользователя уже занято.");
                alert.showAndWait();
            }
        });

        Button backButton = new Button("← Назад");
        backButton.setOnAction(e -> {
            LoginView loginView = new LoginView(controller, () -> {
                MainView mainView = new MainView(controller);
                mainView.show(stage);
            });
            loginView.show(stage);
        });

        VBox layout = new VBox(10);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(30));
        layout.setStyle("-fx-background-color: #f5f5f5;");
        layout.getChildren().addAll(
                titleLabel,
                usernameField, emailField, passwordField, confirmField,
                registerButton, backButton
        );

        Scene scene = new Scene(layout, 800, 600);
        stage.setScene(scene);
        stage.setTitle("Регистрация - Здоровое Питание");
        stage.setMaximized(true);
        stage.show();
    }
}