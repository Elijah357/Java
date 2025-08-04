package org.example;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.sql.*;
import java.time.LocalDateTime;

public class IssuePopupController {

    @FXML
    private TextField titleField;

    @FXML
    private TextField authorField;

    @FXML
    private TextField productionYearField;

    @FXML
    private TextField fullNameField;

    @FXML
    private Button issueButton;

    private ObservableList<Book> bookList;


    public void setBookDetails(String title, String author, int productionYear) {
        titleField.setText(title);
        authorField.setText(author);
        productionYearField.setText(String.valueOf(productionYear));
    }


    @FXML
    private void handleIssueBook(ActionEvent event) {
        bookList = FXCollections.observableArrayList();
            try {
                String title = titleField.getText();
                String author = authorField.getText();
                int productionYear = Integer.parseInt(productionYearField.getText());
                String FullName = fullNameField.getText();

                if (title == null || title.trim().isEmpty() || author == null || author.trim().isEmpty()) {
                    showAlert(Alert.AlertType.WARNING, "Invalid Input", "Title and Author fields cannot be empty.");
                    return;
                }

                if (!title.matches("[a-zA-Z\\s]+")) {
                    showAlert(Alert.AlertType.ERROR, "Invalid Input", "Title must only contain alphabetical letters.");
                    return;
                }

                if (!author.matches("[a-zA-Z\\s]+")) {
                    showAlert(Alert.AlertType.ERROR, "Invalid Input", "Author must only contain alphabetical letters.");
                    return;
                }

                if (isBookAvailable(title)) {
                    showAlert(Alert.AlertType.INFORMATION, "Book Issued", "Book issued successfully to " + FullName);

                    Book book = getBookDetailsByTitle(title);
                    if (book != null){
                        insertRecord(book.getBookId(), book.getTitle(), book.getAuthor(), book.getProductionYear(), FullName);
                    }

                    deleteBookFromDatabase(title);
                    bookList.removeIf(b -> b.getBookId() == book.getBookId());

                    Stage currentStage = (Stage) issueButton.getScene().getWindow();
                    currentStage.close();

                } else {
                    addToWaitlist(title, author, productionYear, FullName);
                    showAlert(Alert.AlertType.WARNING, "Book Not Available", "Book not available, added to the waitlist.");
                }
                clearTextFields();

            } catch (NumberFormatException e) {
                showAlert(Alert.AlertType.ERROR, "Invalid Input", "Production Year must be numeric.");
            } catch (SQLException | ClassNotFoundException e) {
                e.printStackTrace();
                showAlert(Alert.AlertType.ERROR, "Database Error", "An error occurred: " + e.getMessage());
            }
        }


    private void deleteBookFromDatabase(String title) throws SQLException, ClassNotFoundException {
        String deleteQuery = "DELETE FROM book WHERE title = ?";
        String deleteQueryy ="DELETE FROM returned WHERE title = ?";
        try (Connection connection = DataBase.getConnection();
             PreparedStatement deletefrombook = connection.prepareStatement(deleteQuery);
             PreparedStatement deletefromreturn = connection.prepareStatement(deleteQueryy)){


            deletefrombook.setString(1, title);
            deletefromreturn.setString(1,title);
            deletefrombook.executeUpdate();
            deletefromreturn.executeUpdate();
        }
    }

    private void showAlert(Alert.AlertType alertType, String title, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void clearTextFields() {
        titleField.clear();
        authorField.clear();
        productionYearField.clear();
        fullNameField.clear();
    }

    private void addToWaitlist( String title, String author, int productionYear, String FullName) throws SQLException, ClassNotFoundException {
        String insertQuery = "INSERT INTO waitlist (title, author, productionYear, FullName) VALUES (?, ?, ?, ?, ?)";
        try (Connection connection = DataBase.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(insertQuery)) {
            preparedStatement.setString(2, title);
            preparedStatement.setString(3, author);
            preparedStatement.setInt(4, productionYear);
            preparedStatement.setString(5, FullName);
            preparedStatement.executeUpdate();
        }
    }

    private boolean isBookAvailable(String title) throws SQLException, ClassNotFoundException {
        String checkQuery = "SELECT * FROM book WHERE title = ?";
        try (Connection connection = DataBase.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(checkQuery)) {
            preparedStatement.setString(1, title);
            ResultSet resultSet = preparedStatement.executeQuery();
            return resultSet.next();
        }
    }

    private Book getBookDetailsByTitle(String title) throws SQLException, ClassNotFoundException {
        String query = "SELECT * FROM book WHERE title = ?";
        try (Connection connection = DataBase.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setString(1, title);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                int bookId = resultSet.getInt("bookId");
                String bookTitle = resultSet.getString("title");
                String author = resultSet.getString("author");
                int productionYear = resultSet.getInt("productionYear");
                Timestamp dateAdded = resultSet.getTimestamp("dateAdded");
                return new Book(bookId, bookTitle, author, productionYear,dateAdded);
            }
            return null;
        }
    }

    private void insertRecord(int bookId, String title, String author, int productionYear, String fullName) throws SQLException, ClassNotFoundException {

        Timestamp issueDate = Timestamp.valueOf(LocalDateTime.now());
        String insertQuery = "INSERT INTO record (bookId, title, author, productionYear, fullName, issueDate) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection connection = DataBase.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(insertQuery)) {
            preparedStatement.setInt(1, bookId);
            preparedStatement.setString(2, title);
            preparedStatement.setString(3, author);
            preparedStatement.setInt(4, productionYear);
            preparedStatement.setString(5, fullName);
            preparedStatement.setTimestamp(6, Timestamp.valueOf(issueDate.toLocalDateTime()));
            preparedStatement.executeUpdate();
        }
    }


}


