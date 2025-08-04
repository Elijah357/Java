package org.example;

import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class investmentcontroller {

    @FXML
    private TableView<invest> Table;

    @FXML
    private TableColumn <invest, String> Car;

    @FXML
    private TableColumn <invest, Integer> Box;
}
