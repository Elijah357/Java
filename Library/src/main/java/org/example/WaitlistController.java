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
import java.util.ResourceBundle;

public class WaitlistController implements Initializable {

    @FXML
    private Button Help;

    @FXML
    private Button Home;

    @FXML
    private Button Back;

    @FXML
    private Button Add;

    @FXML
    private TextField titletextfield;

    @FXML
    private TextField authortextfileld;

    @FXML
    private TextField productionYearfield;

    @FXML
    private TextField fullNamefield;

    @FXML
    private TextField emailtextfield;

    @FXML
    private Button support;

    @FXML
    private TableColumn<Waitlist, String> FullNameColumn;

    @FXML
    private TableColumn<Waitlist, Integer> bookIdColumn;

    @FXML
    private TableColumn<Waitlist, String> titleColumn;

    @FXML
    private TableColumn<Waitlist, String> authorColumn;

    @FXML
    private TableColumn<Waitlist, Integer> productionYearColumn;

    @FXML
    private TableColumn<Waitlist, String> emailColumn;

    @FXML
    private TableView<Waitlist> Table;

    @FXML
    private ImageView backgroundImageView;

    private ObservableList<Waitlist> waitlist;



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



    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        Image image = new Image(getClass().getResourceAsStream("/image/three-books-near-bookshelf.jpg"));
        backgroundImageView.setImage(image);
        waitlist = FXCollections.observableArrayList();
        bookIdColumn.setCellValueFactory(new PropertyValueFactory<>("bookId"));
        titleColumn.setCellValueFactory(new PropertyValueFactory<>("title"));
        authorColumn.setCellValueFactory(new PropertyValueFactory<>("author"));
        productionYearColumn.setCellValueFactory(new PropertyValueFactory<>("productionYear"));
        FullNameColumn.setCellValueFactory(new PropertyValueFactory<>("FullName"));
        emailColumn.setCellValueFactory(new PropertyValueFactory<>("email"));
        Table.setItems(waitlist);


        loadBookData();
    }





    @FXML
    private void loadBookData() {
        String query = "select * from waitlist";
        try (Connection connection = DataBase.getConnection()) {
            assert connection != null;
            try (Statement statement = connection.createStatement();
                 ResultSet resultSet = statement.executeQuery(query)){
                while (resultSet.next()) {
                    int bookId = resultSet.getInt("id");
                    String title = resultSet.getString("title");
                    String author = resultSet.getString("author");
                    int productionYear = resultSet.getInt("productionYear");
                    String fullName = resultSet.getString("fullName");
                    String email = resultSet.getString("email");
                   waitlist.add(new Waitlist(bookId, title, author, productionYear,fullName,email));
                }
            }
        } catch (SQLException | ClassNotFoundException e) {
            System.out.println("Error loading book data: " + e.getMessage());
        }
    }


    @FXML
    private void addToWaitlistDatabase() {
        String title = titletextfield.getText();
        String author = authortextfileld.getText();
        int productionYear = Integer.parseInt(productionYearfield.getText());
        String fullName = fullNamefield.getText();
        String email = emailtextfield.getText();

        String query = "Insert into waitlist (title, author, productionYear, fullName, email) VALUES (? , ? , ? , ? , ?)";
        try(Connection connection = DataBase.getConnection()) {
            assert connection != null;
            try(PreparedStatement preparedStatement = connection.prepareStatement(query)) {

                preparedStatement.setString(1,title);
                preparedStatement.setString(2,author);
                preparedStatement.setInt(3,productionYear);
                preparedStatement.setString(4,fullName);
                preparedStatement.setString(5,email);


                int insertedRows = preparedStatement.executeUpdate();

                if (insertedRows > 0) {

                    showAlert(Alert.AlertType.INFORMATION, "Success", "Added to waitlist successfully");
                    


                    waitlist.add(new Waitlist( 1,title, author, productionYear, fullName, email));
                    titletextfield.clear();
                    authortextfileld.clear();
                    productionYearfield.clear();
                    fullNamefield.clear();
                    emailtextfield.clear();
                } else {
                    showAlert(Alert.AlertType.ERROR, "Error", "Failed to add to waitlist.");
                }
            }
        } catch (SQLException | ClassNotFoundException  e) {
            System.out.println("Error adding book to waitlist" + e.getMessage());
        }


    }


    private void showAlert(Alert.AlertType alertType, String title, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}




