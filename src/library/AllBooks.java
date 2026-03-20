package library;

import java.util.List;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class AllBooks extends Application {

    @SuppressWarnings("unchecked")
	@Override
    public void start(Stage primaryStage) throws Exception {
        TableView<Book> tableView;
        Label lblTitle;
        Button btnRefresh, btnClose;

        lblTitle = new Label("ALL BOOKS IN LIBRARY");
        lblTitle.relocate(100, 20);
        lblTitle.setStyle("-fx-font-weight: bold; -fx-font-size: 16px;");

        tableView = new TableView<>();
        tableView.setPrefHeight(200);
        tableView.setPrefWidth(550);
        tableView.relocate(20, 60);

        // Columns mapped to Book.java fields
        TableColumn<Book, Integer> col1 = new TableColumn<>("BID");
        col1.setCellValueFactory(new PropertyValueFactory<>("bid"));
        col1.setPrefWidth(50);

        TableColumn<Book, String> col2 = new TableColumn<>("TITLE");
        col2.setCellValueFactory(new PropertyValueFactory<>("title"));
        col2.setPrefWidth(150);

        TableColumn<Book, String> col3 = new TableColumn<>("AUTHOR");
        col3.setCellValueFactory(new PropertyValueFactory<>("author"));
        col3.setPrefWidth(120);

        TableColumn<Book, String> col4 = new TableColumn<>("STATUS");
        col4.setCellValueFactory(new PropertyValueFactory<>("status"));
        col4.setPrefWidth(100);

        tableView.getColumns().addAll(col1, col2, col3, col4);

        // Load data from Database
        List<Book> books = new BookDatabase().all(); 
        if(books != null) {
            for(Book b : books) {
                tableView.getItems().add(b);
            }
        }

        btnClose = new Button("BACK TO DASHBOARD");
        btnClose.relocate(150, 290);
        btnClose.setOnAction(event -> {
            try {
                new DashBoard().start(new Stage());
                primaryStage.close();
            } catch (Exception e) { e.printStackTrace(); }
        });

        btnRefresh = new Button("REFRESH");
        btnRefresh.relocate(20, 290);

        Pane pane = new Pane();
        pane.getChildren().addAll(lblTitle, tableView, btnRefresh, btnClose);
        primaryStage.setScene(new Scene(pane, 600, 350));
        primaryStage.setTitle("Library Inventory");
        primaryStage.show();
    }
}