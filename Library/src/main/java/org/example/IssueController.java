package org.example;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.ResourceBundle;

public class IssueController implements Initializable {

    @FXML
    private Button Help;

    @FXML
    private Button Home;

    @FXML
    private Button Back;


       @FXML
       private Button view;


        @FXML
        private TableColumn<Book, Integer> bookIdColumn;

        @FXML
        private TableColumn<Book, String> titleColumn;

        @FXML
        private TableColumn<Book, String> authorColumn;

        @FXML
        private TableColumn<Book, Integer> productionYearColumn;

        @FXML
        private TableView<Book> Table;


        @FXML
        private ImageView backgroundImageView;

        private ObservableList<Book> bookList;







        @FXML
        private void handleHelpclick(ActionEvent event) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("helpPage.fxml"));
                Parent menuRoot = loader.load();
                Scene menuScene = new Scene(menuRoot);

                Stage currentStage = (Stage) Help.getScene().getWindow();
                currentStage.setScene(menuScene);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        @FXML
        private void handleHomeclick(ActionEvent event) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("WelcomePage.fxml"));
                Parent menuRoot = loader.load();
                Scene menuScene = new Scene(menuRoot);

                Stage currentStage = (Stage) Home.getScene().getWindow();
                currentStage.setScene(menuScene);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        @FXML
        private void handleBackpclick(ActionEvent event) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("MenuPage.fxml"));
                Parent menuRoot = loader.load();
                Scene menuScene = new Scene(menuRoot);

                Stage currentStage = (Stage) Back.getScene().getWindow();
                currentStage.setScene(menuScene);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }





        @Override
        public void initialize(URL url, ResourceBundle resourceBundle) {
            Image image = new Image(getClass().getResourceAsStream("/image/libbbbb.jpg"));
            backgroundImageView.setImage(image);
            bookList = FXCollections.observableArrayList();
            bookIdColumn.setCellValueFactory(new PropertyValueFactory<>("bookId"));
            titleColumn.setCellValueFactory(new PropertyValueFactory<>("title"));
            authorColumn.setCellValueFactory(new PropertyValueFactory<>("author"));
            productionYearColumn.setCellValueFactory(new PropertyValueFactory<>("productionYear"));

            Table.setItems(bookList);
            loadBookData();

            Table.setRowFactory(tv -> {
                TableRow<Book> row = new TableRow<>();
                row.setOnMouseClicked(event -> {
                    if (!row.isEmpty() && event.getClickCount() == 1) { // Single click
                        Book selectedBook = row.getItem();
                        openIssuePopup(selectedBook);
                    }
                });
                return row;
            });
        }

      private void openIssuePopup(Book selectedBook) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("IssuePopup.fxml"));
            Parent root = loader.load();

            IssuePopupController popupController = loader.getController();


            popupController.setBookDetails(selectedBook.getTitle(), selectedBook.getAuthor(), selectedBook.getProductionYear());

            Stage popupStage = new Stage();
            popupStage.setTitle("Issue Book");
            popupStage.setScene(new Scene(root));
            popupStage.showAndWait();
            loadBookData();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }





       private  void loadBookData () {
            bookList.clear();
            String query = "select * from book";
            try (Connection connection = DataBase.getConnection()) {
                assert connection != null;
                try (Statement statement = connection.createStatement();
                     ResultSet resultSet = statement.executeQuery(query)){
                    while (resultSet.next()) {
                        int bookId = resultSet.getInt("bookId");
                        String title = resultSet.getString("title");
                        String author = resultSet.getString("author");
                        int productionYear = resultSet.getInt("productionYear");
                        Timestamp dateAdded = resultSet.getTimestamp("dateAdded");
                        bookList.add(new Book(bookId, title, author, productionYear,dateAdded));
                    }
                }
            } catch (SQLException | ClassNotFoundException e) {
                System.out.println("Error loading book data: " + e.getMessage());
            }
        }


        private void Connect(){
        }
       @FXML
       private void handleViewRecords(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("RecordPopup.fxml"));
            Parent root = loader.load();


            RecordPopupController popupController = loader.getController();


            ObservableList<Record> recordList = FXCollections.observableArrayList();
            String query = "SELECT * FROM record";
            try (Connection connection = DataBase.getConnection();
                 Statement statement = connection.createStatement();
                 ResultSet resultSet = statement.executeQuery(query)) {

                while (resultSet.next()) {
                    int recordId = resultSet.getInt("recordId");
                    int bookId = resultSet.getInt("bookId");
                    String title = resultSet.getString("title");
                    String author = resultSet.getString("author");
                    int productionYear = resultSet.getInt("productionYear");
                    String fullName = resultSet.getString("fullName");
                    Timestamp issueDate = resultSet.getTimestamp("issueDate");
                    recordList.add(new Record(recordId, bookId, title, author,productionYear, fullName,issueDate ));
                }
            }
            popupController.setRecords(recordList);

            Stage popupStage = new Stage();
            popupStage.setTitle("View Records");
            popupStage.setScene(new Scene(root));
            popupStage.showAndWait();
        } catch (IOException | SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }










}

