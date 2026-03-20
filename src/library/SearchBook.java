package library;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class SearchBook extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        // Labels and TextFields
        Label lblTitle = new Label("BOOK MANAGEMENT (SEARCH/UPDATE/DELETE)"); 
        lblTitle.relocate(50, 20);
        lblTitle.setStyle("-fx-font-weight: bold;");

        Label lblBid = new Label("BOOK ID"); lblBid.relocate(50, 70);
        TextField txtBid = new TextField(); txtBid.relocate(150, 70);
        
        Label lblTitleRow = new Label("TITLE"); lblTitleRow.relocate(50, 110);
        TextField txtTitle = new TextField(); txtTitle.relocate(150, 110);

        Label lblAuthorRow = new Label("AUTHOR"); lblAuthorRow.relocate(50, 150);
        TextField txtAuthor = new TextField(); txtAuthor.relocate(150, 150);
        
        // --- SEARCH ACTION ---
        Button btnSearch = new Button("SEARCH"); btnSearch.relocate(320, 70);
        btnSearch.setOnAction(event -> {
            try {
                int bid = Integer.parseInt(txtBid.getText());
                Book book = new BookDatabase().search(bid);
                if(book != null) {
                    txtTitle.setText(book.getTitle());
                    txtAuthor.setText(book.getAuthor()); // Now we have the field for author
                } else {
                    new Alert(Alert.AlertType.WARNING, "Book Not Found!").show();
                }
            } catch (NumberFormatException e) {
                new Alert(Alert.AlertType.ERROR, "Please enter a valid Numeric ID").show();
            }
        });

        // --- UPDATE ACTION ---
        Button btnUpdate = new Button("UPDATE"); btnUpdate.relocate(150, 200);
        btnUpdate.setOnAction(e -> {
            Book b = new Book();
            b.setBid(Integer.parseInt(txtBid.getText()));
            b.setTitle(txtTitle.getText());
            b.setAuthor(txtAuthor.getText());
            b.setCategory("General"); // Default or you can add a field for this
            
            if (new BookDatabase().update(b)) {
                new Alert(Alert.AlertType.INFORMATION, "Book Updated Successfully!").show();
            }
        });

        // --- DELETE ACTION ---
        Button btnDelete = new Button("DELETE"); btnDelete.relocate(230, 200);
        btnDelete.setStyle("-fx-background-color: #ff9999;");
        btnDelete.setOnAction(e -> {
            int bid = Integer.parseInt(txtBid.getText());
            if (new BookDatabase().delete(bid)) {
                new Alert(Alert.AlertType.INFORMATION, "Book Deleted!").show();
                txtBid.clear();
                txtTitle.clear();
                txtAuthor.clear();
            }
        });

        Button btnClose = new Button("BACK"); btnClose.relocate(150, 250);
        btnClose.setOnAction(e -> {
            try {
                new DashBoard().start(new Stage());
                primaryStage.close();
            } catch (Exception ex) { ex.printStackTrace(); }
        });

        // IMPORTANT: All buttons must be added here to be visible
        Pane pane = new Pane();
        pane.getChildren().addAll(lblTitle, lblBid, txtBid, lblTitleRow, txtTitle, 
                                  lblAuthorRow, txtAuthor, btnSearch, btnUpdate, 
                                  btnDelete, btnClose);
        
        primaryStage.setScene(new Scene(pane, 450, 350));
        primaryStage.setTitle("LBMS - Manage Books");
        primaryStage.show();
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}