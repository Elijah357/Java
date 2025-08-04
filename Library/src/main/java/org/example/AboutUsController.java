package org.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

import java.io.IOException;

public class AboutUsController {

    @FXML
    private Button Help;

    @FXML
    private Button Home;

    @FXML
    private ImageView backgroundImageView;

    @FXML
    private void initialize() {
        Image image = new Image(getClass().getResourceAsStream("/image/large-collection-old-books-wooden-shelves-generated-by-ai.jpg"));

        backgroundImageView.setImage(image);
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
    private void handleSupportClick(ActionEvent event) {
        try {
            String email = "toluomoniyi9@gmail.com";
            String mailto = "mailto:" + email;


            Main.getAppHostServices().showDocument(mailto);
        } catch (Exception e) {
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
}
