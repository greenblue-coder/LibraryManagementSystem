package library;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class DashBoard extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        Label lblTitle;
        // Declare all buttons here first
        Button btnNew, btnSearch, btnAll, btnLogout;

        lblTitle = new Label("LIBRARY MANAGEMENT DASHBOARD");
        lblTitle.relocate(80, 20);
        lblTitle.setStyle("-fx-font-weight: bold; -fx-font-size: 18px; -fx-text-fill: #2c3e50;");

        // 1. ADD NEW BOOK
        btnNew = new Button("ADD NEW BOOK");
        btnNew.relocate(150, 80);
        btnNew.setPrefWidth(150);
        btnNew.setOnAction(event -> {
            try {
                // Make sure this matches the class name you kept!
                new AddNewBook().start(new Stage()); 
                primaryStage.close();
            } catch (Exception e) { e.printStackTrace(); }
        });
        
        // 2. SEARCH BOOKS
        btnSearch = new Button("SEARCH BOOKS");
        btnSearch.relocate(150, 130);
        btnSearch.setPrefWidth(150);
        btnSearch.setOnAction(event -> {
            try {
                new SearchBook().start(new Stage());
                // Keep dashboard open for search usually
            } catch (Exception e) { e.printStackTrace(); }
        });

        // 3. VIEW ALL BOOKS (Inventory)
        btnAll = new Button("VIEW ALL BOOKS");
        btnAll.relocate(150, 180);
        btnAll.setPrefWidth(150);
        btnAll.setOnAction(event -> {
            try {
                new AllBooks().start(new Stage());
            } catch (Exception e) { e.printStackTrace(); }
        });

        // 4. LOGOUT
        btnLogout = new Button("LOGOUT");
        btnLogout.relocate(150, 230);
        btnLogout.setPrefWidth(150);
        btnLogout.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white;");
        btnLogout.setOnAction(event -> {
            try {
                new LoginPage().start(new Stage());
                primaryStage.close();
            } catch (Exception e) { e.printStackTrace(); }
        });

        Pane pane = new Pane();
        // Add all declared buttons to the pane
        pane.getChildren().addAll(lblTitle, btnNew, btnSearch, btnAll, btnLogout);

        Scene scene = new Scene(pane, 450, 350);
        primaryStage.setScene(scene);
        primaryStage.setTitle("LBMS Dashboard");
        primaryStage.show();
    }
}