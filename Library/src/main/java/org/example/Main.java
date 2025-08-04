package org.example;

import javafx.application.Application;
import javafx.application.HostServices;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.w3c.dom.ranges.Range;

import java.io.IOException;

public class Main extends Application {
        
        private static HostServices hostServices;

        @Override
        public void start(Stage stage) throws IOException {

                hostServices = getHostServices();
                FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("WelcomePage.fxml"));
                Scene scene = new Scene(fxmlLoader.load(), 320, 240);
                stage.setScene(scene);
                stage.show();
        }

        public static HostServices getAppHostServices() {
                return hostServices;
        }

        public static void main(String[] args) {
,                launch();
        }
}