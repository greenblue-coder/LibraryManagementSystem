package library;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class LoginPage extends Application {

    public static void main(String[] args) {
        launch(args); // This is the "Main Type" Eclipse is looking for!
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        Label lblTitle, lblUser, lblPass;
        TextField txtUser;
        PasswordField txtPass;
        Button btnLogin, btnClose;

        // Title
        lblTitle = new Label("LBMS LOGIN SYSTEM");
        lblTitle.relocate(100, 20);
        lblTitle.setStyle("-fx-font-weight: bold; -fx-font-size: 16px;");

        // Username
        lblUser = new Label("Username");
        lblUser.relocate(50, 70);
        txtUser = new TextField();
        txtUser.relocate(150, 70);

        // Password
        lblPass = new Label("Password");
        lblPass.relocate(50, 110);
        txtPass = new PasswordField();
        txtPass.relocate(150, 110);

        // Buttons
        btnLogin = new Button("LOGIN");
        btnLogin.relocate(150, 160);
        
        // LOGIN ACTION 
        btnLogin.setOnAction(event -> {
            String user = txtUser.getText();
            String pass = txtPass.getText();

            if (user.equals("admin") && pass.equals("1234")) {
                try {
                    // 1. Open the Dashboard
                    new DashBoard().start(new Stage()); 
                    // 2. Close the Login Page
                    primaryStage.close(); 
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } else {
                // Show a simple error message in console or alert
                System.out.println("Invalid Username or Password");
                Alert alert = new Alert(Alert.AlertType.ERROR, "Login Failed!");
                alert.show();
            }
        });

        btnClose = new Button("CLOSE");
        btnClose.relocate(220, 160);
        btnClose.setOnAction(e -> primaryStage.close());

        Pane pane = new Pane();
        pane.getChildren().addAll(lblTitle, lblUser, txtUser, lblPass, txtPass, btnLogin, btnClose);

        Scene scene = new Scene(pane, 400, 250);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Library Login");
        primaryStage.show();
    }

}