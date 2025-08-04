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

public class HelpPageController {

        @FXML
        private Button About;

        @FXML
        private Button Home;

        @FXML
        private Button support;

       @FXML
       private ImageView backgroundImageView;

       @FXML
       private void initialize() {
        Image image = new Image(getClass().getResourceAsStream("/image/liiiiiiiiiii.jpg"));

        backgroundImageView.setImage(image);
       }



        @FXML
        private void handleAboutclick(ActionEvent event) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("aboutUsPage.fxml"));
                Parent menuRoot = loader.load();
                Scene menuScene = new Scene(menuRoot);

                Stage currentStage = (Stage) About.getScene().getWindow();
                currentStage.setScene(menuScene);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        @FXML
        private void handleSupportClick(ActionEvent event){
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


