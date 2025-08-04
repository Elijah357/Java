package org.example;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ResourceBundle;

public class addBookController implements Initializable {

    @FXML
    private Button Help;

    @FXML
    private Button Home;

    @FXML
    private Button Back;

    @FXML
    private Button Add;


    @FXML
    private TableColumn<Book, Integer> bookIdColumn;

    @FXML
    private TableColumn<Book, String> titleColumn;

    @FXML
    private TableColumn<Book, String> authorColumn;

    @FXML
    private TableColumn<Book, Integer> productionYearColumn;

    @FXML
    private TableColumn<Book, Timestamp> dateColumn;

    @FXML
    private TableView<Book> Table;


    @FXML
    private TextField titleTextfield;

    @FXML
    private TextField authorTextfield;

    @FXML
    private TextField productionYearTextfield;


    private ObservableList<Book> bookList;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        Image image = new Image(getClass().getResourceAsStream("/image/three-books-near-bookshelf.jpg"));
        backgroundImageView.setImage(image);

        bookList = FXCollections.observableArrayList();
        bookIdColumn.setCellValueFactory(new PropertyValueFactory<>("bookId"));
        titleColumn.setCellValueFactory(new PropertyValueFactory<>("title"));
        authorColumn.setCellValueFactory(new PropertyValueFactory<>("author"));
        productionYearColumn.setCellValueFactory(new PropertyValueFactory<>("productionYear"));
        dateColumn.setCellValueFactory(new PropertyValueFactory<>("dateAdded"));

        Table.setItems(bookList);
        loadBookData();
    }


    @FXML
    private void addBookToDatabase(ActionEvent event) {
        try {
            int bookId = generateUniqueBookId();
            String title = titleTextfield.getText();
            String author = authorTextfield.getText();
            int productionYear = Integer.parseInt(productionYearTextfield.getText());
            Timestamp dateAdded = Timestamp.valueOf(LocalDateTime.now());
            String insertQuery = "INSERT INTO book (bookId, title, author, productionYear, dateAdded) VALUES (?, ?, ?, ?, ?)";
            try (Connection connection = DataBase.getConnection()) {
                assert connection != null;
                try (PreparedStatement preparedStatement = connection.prepareStatement(insertQuery)) {

                    preparedStatement.setInt(1, bookId);
                    preparedStatement.setString(2, title);
                    preparedStatement.setString(3, author);
                    preparedStatement.setInt(4, productionYear);
                    preparedStatement.setTimestamp(5, Timestamp.valueOf(dateAdded.toLocalDateTime()));

                    preparedStatement.executeUpdate();

                    showAlert(Alert.AlertType.INFORMATION, "Book Added", "Book successfully Added ");

                    addBookToList(bookId, title, author, productionYear, dateAdded);

                    checkAndNotifyWaitlist(title, author, productionYear);

                }
            } catch (SQLException | ClassNotFoundException e) {
                e.printStackTrace();
            }
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Invalid Input", "Book ID and Production Year must be numeric.");
        }
        clearTextFields();
    }


    @FXML
    private ImageView backgroundImageView;


    private void addBookToList(int bookId, String title, String author, int productionYear, Timestamp dateAdded) {
        Book book = new Book(bookId, title, author, productionYear, dateAdded);
        bookList.add(book);
        clearTextFields();
    }

    private void loadBookData() {
        bookList.clear();
        String query = "select * from book";
        try (Connection connection = DataBase.getConnection()) {
            assert connection != null;
            try (Statement statement = connection.createStatement();
                 ResultSet resultSet = statement.executeQuery(query)) {
                while (resultSet.next()) {
                    int bookId = resultSet.getInt("bookId");
                    String title = resultSet.getString("title");
                    String author = resultSet.getString("author");
                    int productionYear = resultSet.getInt("productionYear");
                    Timestamp dateAdded = resultSet.getTimestamp("dateAdded");
                    bookList.add(new Book(bookId, title, author, productionYear, dateAdded));
                }
            }
        } catch (SQLException | ClassNotFoundException e) {
            System.out.println("Error loading book data: " + e.getMessage());
        }
    }


    private int generateUniqueBookId() {
        int bookId;
        boolean isUnique;
        do {
            bookId = (int) (Math.random() * 100);
            isUnique = checkIfBookIdIsUnique(bookId);
        } while (!isUnique);
        return bookId;
    }

    private boolean checkIfBookIdIsUnique(int bookId) {
        String query = "SELECT COUNT(*) FROM book WHERE bookId = ?";
        try (Connection connection = DataBase.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setInt(1, bookId);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    return resultSet.getInt(1) == 0;
                }
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return false;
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
    private void handleBackclick(ActionEvent event) {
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

    private void clearTextFields() {
        titleTextfield.clear();
        authorTextfield.clear();
        productionYearTextfield.clear();
    }


    private void checkAndNotifyWaitlist(String title, String author, int productionYear) throws SQLException, ClassNotFoundException {
        String query = "SELECT * FROM waitlist WHERE title = ? AND author = ? AND productionYear = ?";
        try (Connection connection = DataBase.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setString(1, title);
            preparedStatement.setString(2, author);
            preparedStatement.setInt(3, productionYear);


            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                boolean isLoop =  false;
                while (resultSet.next()) {
                    String fullName = resultSet.getString("fullName");
                    String email = resultSet.getString("email");


                    showAlert(Alert.AlertType.INFORMATION, "Notify User",
                            "Notify " + fullName + " that the book is available.");

                    sendEmailNotification(email, title);



                }
            }
        } catch (SQLException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    private void showAlert(Alert.AlertType alertType, String title, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }


    private void sendEmailNotification(String recipientEmail, String bookTitle) {

        String subject = "Book Available Notification";
        String body = "Dear User,\n\nThe book '" + bookTitle + "' is now available for borrowing.";

        String mailtoLink = "mailto:" + recipientEmail
                + "?subject=" + encodeValue(subject)
                + "&body=" + encodeValue(body);

        try {
            Main.getAppHostServices().showDocument(mailtoLink);
            showAlert(Alert.AlertType.INFORMATION, "Email Opened", "Email client opened for recipient: " + recipientEmail);
        } catch (Exception e) {
            System.out.println("Error opening email client: " + e.getMessage());
            showAlert(Alert.AlertType.ERROR, "Error", "Could not open email client.");
        }
    }

    private String encodeValue(String value) {
        try {
            return java.net.URLEncoder.encode(value, "UTF-8").replace("+", "%20");
        } catch (Exception e) {
            return value;
        }
    }



}

















