package com.healthyfood;

import com.healthyfood.controllers.AppController;
import com.healthyfood.views.LoginView;
import com.healthyfood.views.MainView;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        AppController controller = new AppController();

        LoginView loginView = new LoginView(controller, () -> {
            MainView mainView = new MainView(controller);
            mainView.show(primaryStage);
        });
        loginView.show(primaryStage);
    }

    public static void main(String[] args) {
        launch(args);
    }
}