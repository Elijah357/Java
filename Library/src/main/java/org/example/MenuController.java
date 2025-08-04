package org.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class MenuController {

    @FXML
    private Button addBook;

    @FXML
    private Button returnBook;

    @FXML
    private Button borrowBook;

    @FXML
    private Button viewWaitlist;

    @FXML
    private Button Home;

    @FXML
    private Button Help;

    @FXML
    private Button support;

    @FXML
    private ImageView backgroundImageView;

    @FXML
    private TextField Searchfield;

    @FXML
    private Button Search;

    @FXML
    private void initialize() {
        Image image = new Image(getClass().getResourceAsStream("/image/shutterstock_633300695-scaled.jpg"));

        backgroundImageView.setImage(image);
    }


    @FXML
    private void handleaddBookclick(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("addBookpage.fxml"));
            Parent menuRoot = loader.load();
            Scene menuScene = new Scene(menuRoot);

            Stage currentStage = (Stage) addBook.getScene().getWindow();
            currentStage.setScene(menuScene);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handlereturnBookclick(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("returnBookpage.fxml"));
            Parent menuRoot = loader.load();
            Scene menuScene = new Scene(menuRoot);

            Stage currentStage = (Stage) returnBook.getScene().getWindow();
            currentStage.setScene(menuScene);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleborrowBookclick(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("borrowBookpage.fxml"));
            Parent menuRoot = loader.load();
            Scene menuScene = new Scene(menuRoot);

            Stage currentStage = (Stage) borrowBook.getScene().getWindow();
            currentStage.setScene(menuScene);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    @FXML
    private void handleviewWaitlistclick(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("viewWaitlistpage.fxml"));
            Parent menuRoot = loader.load();
            Scene menuScene = new Scene(menuRoot);

            Stage currentStage = (Stage) viewWaitlist.getScene().getWindow();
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
    private void handleSearch() {
        try {
            String title = Searchfield.getText();

            if (title == null || title.trim().isEmpty()) {
                showAlert(Alert.AlertType.WARNING, "Invalid Input", "Title field cannot be empty.");
                return;
            }

            if (!title.matches("[a-zA-Z\\s]+")) {
                showAlert(Alert.AlertType.ERROR, "Invalid Input", "Title must only contain alphabetical letters.");
                return;
            }

            if (isBookAvailable(title)) {
                openSearchResultsPopup(title);
            } else {
                showAlert(Alert.AlertType.WARNING, "Book Not Available", "No books found matching the title.");
            }

            clearTextFields();
        } catch (SQLException | IOException | ClassNotFoundException e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Database Error", "An error occurred: " + e.getMessage());
        }
    }

    private boolean isBookAvailable(String title) throws SQLException, ClassNotFoundException {
        String searchQuery = "SELECT COUNT(*) AS count FROM book WHERE title LIKE ?";
        try (Connection connection = DataBase.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(searchQuery)) {
            preparedStatement.setString(1, "%" + title + "%");
            ResultSet resultSet = preparedStatement.executeQuery();
            return resultSet.next() && resultSet.getInt("count") > 0;
        }
    }

    private void openSearchResultsPopup(String title) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("SearchResult.fxml"));
        Parent popupRoot = loader.load();

        SearchResultController controller = loader.getController();
        controller.setSearchTitle(title); // Pass the search title to the controller

        Stage popupStage = new Stage();
        popupStage.setTitle("Search Results");
        popupStage.setScene(new Scene(popupRoot));
        popupStage.show();
    }

    @FXML
    private void handleSupportClick(ActionEvent event) {
        try {
            String email = "toluomoniyi9@gmail.com";
            String mailto = "mailto:" + email;


            Main.getAppHostServices().showDocument(mailto);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void clearTextFields(){
        Searchfield.clear();
    }


    private void showAlert(Alert.AlertType error, String title, String content) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setContentText(content);
        alert.showAndWait();
    }



}
