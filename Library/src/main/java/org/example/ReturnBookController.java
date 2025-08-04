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
import java.time.ZoneId;
import java.util.ResourceBundle;

public class ReturnBookController implements Initializable {

    @FXML
    private Button Help;

    @FXML
    private  Button Home;

    @FXML
    private Button Back;

    @FXML
    private Button Return;


    @FXML
    private TextField titleTextfield;

    @FXML
    private TextField authorTextfield;

    @FXML
    private TextField productionYearTextfield;

    @FXML
    private TextField FullNameTextfield;

    @FXML
    private TableColumn<Return, Integer> bookIdColumn;

    @FXML
    private TableColumn<Return, Integer> productionYearColumn;

    @FXML
    private TableColumn<Return, String> titleColumn;

    @FXML
    private TableColumn<Return, String> authorColumn;

    @FXML
    private TableColumn<Return, String> FullNameColumn;

    @FXML
    private TableColumn<Return, Timestamp> dateColumn;

    @FXML
    private TableView<Return> Table;

    @FXML
    private ImageView backgroundImageView;

    private ObservableList<Return> returns;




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
        Image image = new Image(getClass().getResourceAsStream("/image/library-with-books.jpg"));
        backgroundImageView.setImage(image);

        returns = FXCollections.observableArrayList();
        bookIdColumn.setCellValueFactory(new PropertyValueFactory<>("bookId"));
        titleColumn.setCellValueFactory(new PropertyValueFactory<>("title"));
        authorColumn.setCellValueFactory(new PropertyValueFactory<>("author"));
        productionYearColumn.setCellValueFactory(new PropertyValueFactory<>("productionYear"));
        FullNameColumn.setCellValueFactory(new PropertyValueFactory<>("FullName"));
        dateColumn.setCellValueFactory(new PropertyValueFactory<>("returnDate"));

        Table.setItems(returns);
        loadBookData();
    }

    private void loadBookData() {
        String query = "SELECT * FROM returned";
        returns.clear();

        try (Connection connection = DataBase.getConnection()) {
            assert connection != null;
            try (Statement statement = connection.createStatement();
                 ResultSet resultSet = statement.executeQuery(query)) {

                while (resultSet.next()) {
                    int bookId = resultSet.getInt("bookId");
                    String title = resultSet.getString("title");
                    String author = resultSet.getString("author");
                    int productionYear = resultSet.getInt("productionYear");
                    String FullName = resultSet.getString("FullName");
                    Timestamp returnDate = resultSet.getTimestamp("returnDate");

                    returns.add(new Return(bookId, title, author, productionYear, FullName, returnDate));
                }
            }
        } catch (SQLException | ClassNotFoundException e) {
            System.out.println("Error loading book data: " + e.getMessage());
        }
    }

    @FXML
    private void addBookToDatabase(ActionEvent event) {
        try {
            int bookId = generateUniqueBookId();
            String title = titleTextfield.getText();
            String author = authorTextfield.getText();
            int productionYear = Integer.parseInt(productionYearTextfield.getText());
            String FullName = FullNameTextfield.getText();
            Timestamp returnDate = Timestamp.valueOf(LocalDateTime.now());

            String insertBookQuery = "INSERT INTO book (bookId, title, author, productionYear) VALUES (?, ?, ?, ?)";
            try (Connection connection = DataBase.getConnection();
                 PreparedStatement preparedStatement = connection.prepareStatement(insertBookQuery)) {

                preparedStatement.setInt(1, bookId);
                preparedStatement.setString(2, title);
                preparedStatement.setString(3, author);
                preparedStatement.setInt(4, productionYear);
                preparedStatement.executeUpdate();
            }

            String insertReturnQuery = "INSERT INTO returned (bookId, title, author, productionYear, FullName, returnDate) VALUES (?, ?, ?, ?, ?, ?)";
            try (Connection connection = DataBase.getConnection();
                 PreparedStatement preparedStatement = connection.prepareStatement(insertReturnQuery)) {

                preparedStatement.setInt(1, bookId);
                preparedStatement.setString(2, title);
                preparedStatement.setString(3, author);
                preparedStatement.setInt(4, productionYear);
                preparedStatement.setString(5, FullName);
                preparedStatement.setTimestamp(6, Timestamp.valueOf(returnDate.toLocalDateTime()));
                preparedStatement.executeUpdate();

                showAlert(Alert.AlertType.INFORMATION, "Book Returned", "Book successfully Returned.");
                addReturnToList(bookId, title, author, productionYear, FullName, Timestamp.valueOf(returnDate.toLocalDateTime()));
            }
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Invalid Input", "Book ID and Production Year must be numeric.");
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        clearTextFields();
    }


    private void addReturnToList(int bookId, String title, String author, int productionYear, String FullName, Timestamp returnDate) {
        Return aReturn = new Return(bookId, title, author, productionYear, FullName, returnDate);
        returns.add(aReturn);
    }

    private void clearTextFields() {
        titleTextfield.clear();
        authorTextfield.clear();
        productionYearTextfield.clear();
        FullNameTextfield.clear();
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


    private void showAlert(Alert.AlertType alertType, String title, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
