package library;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class AddNewBook extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        Label lblTitle, lblBid, lblName, lblAuthor, lblCat;
        TextField txtBid, txtName, txtAuthor;
        ComboBox<String> cmbCat;
        Button btnSave, btnBack;

        lblTitle = new Label("ADD NEW BOOK TO INVENTORY");
        lblTitle.relocate(100, 20);
        lblTitle.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");

        lblBid = new Label("Book ID (BID)");
        lblBid.relocate(50, 70);
        txtBid = new TextField();
        txtBid.relocate(150, 70);

        lblName = new Label("Title");
        lblName.relocate(50, 110);
        txtName = new TextField();
        txtName.relocate(150, 110);

        lblAuthor = new Label("Author");
        lblAuthor.relocate(50, 150);
        txtAuthor = new TextField();
        txtAuthor.relocate(150, 150);

        lblCat = new Label("Category");
        lblCat.relocate(50, 190);
        cmbCat = new ComboBox<>();
        cmbCat.getItems().addAll("Science", "Fiction", "History", "Technology");
        cmbCat.relocate(150, 190);

        btnSave = new Button("SAVE BOOK");
        btnSave.relocate(150, 240);
        btnSave.setOnAction(event -> {
            // 1. Collect data from UI
            Book book = new Book();
            book.setBid(Integer.parseInt(txtBid.getText()));
            book.setTitle(txtName.getText());
            book.setAuthor(txtAuthor.getText());
            book.setCategory(cmbCat.getValue());
            book.setStatus("Available");

            // 2. Send to Database
            boolean isSaved = new BookDatabase().save(book);

            // 3. Feedback to User
            if(isSaved) {
                Alert alert = new Alert(Alert.AlertType.INFORMATION, "Book Saved Successfully!");
                alert.show();
                // Clear fields for next entry
                txtBid.clear();
                txtName.clear();
                txtAuthor.clear();
            } else {
                Alert alert = new Alert(Alert.AlertType.ERROR, "Failed to save book. Check console.");
                alert.show();
            }
        });

        btnBack = new Button("BACK");
        btnBack.relocate(250, 240);
        btnBack.setOnAction(e -> {
            try {
                new DashBoard().start(new Stage());
                primaryStage.close();
            } catch (Exception ex) { ex.printStackTrace(); }
        });

        Pane pane = new Pane();
        pane.getChildren().addAll(lblTitle, lblBid, txtBid, lblName, txtName, lblAuthor, txtAuthor, lblCat, cmbCat, btnSave, btnBack);
        
        primaryStage.setScene(new Scene(pane, 450, 350));
        primaryStage.setTitle("Add Book");
        primaryStage.show();
    }
}