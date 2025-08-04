package org.example;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.net.URL;
import java.sql.*;
import java.util.ResourceBundle;

public class RecordPopupController implements Initializable {


    @FXML
    private Button closeButton;

    @FXML
    private TableColumn<Record, Integer> recordIdColumn;

    @FXML
    private TableColumn<Record, Integer> bookIdColumn;

    @FXML
    private TableColumn<Record, String> titleColumn;

    @FXML
    private TableColumn<Record, String> authorColumn;

    @FXML
    private TableColumn<Record, String> fullNameColumn;

    @FXML
    private TableColumn<Record, Integer> productionYearColumn;

    @FXML
    private TableColumn<Record, Timestamp> dateColumn;

    @FXML
    private TableView<Record> Table;

    private ObservableList<Record> recordList;


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        recordList = FXCollections.observableArrayList();
        recordIdColumn.setCellValueFactory(new PropertyValueFactory<>("recordId"));
        bookIdColumn.setCellValueFactory(new PropertyValueFactory<>("bookId"));
        titleColumn.setCellValueFactory(new PropertyValueFactory<>("title"));
        authorColumn.setCellValueFactory(new PropertyValueFactory<>("author"));
        productionYearColumn.setCellValueFactory(new PropertyValueFactory<>("productionYear"));
        fullNameColumn.setCellValueFactory(new PropertyValueFactory<>("fullName"));
        dateColumn.setCellValueFactory(new PropertyValueFactory<>("issueDate"));

        Table.setItems(recordList);
        loadBookData();
    }

    private void loadBookData() {
        recordList.clear();
        String query = "select * from record";
        try (Connection connection = DataBase.getConnection()) {
            assert connection != null;
            try (Statement statement = connection.createStatement();
                 ResultSet resultSet = statement.executeQuery(query)) {
                while (resultSet.next()) {
                    int recordId = resultSet.getInt("recordId");
                    int bookId = resultSet.getInt("bookId");
                    String title = resultSet.getString("title");
                    String author = resultSet.getString("author");
                    int productionYear = resultSet.getInt("productionYear");
                    String fullName = resultSet.getString("fullName");
                    Timestamp issueDate = resultSet.getTimestamp("issueDate");
                    recordList.add(new Record(recordId, bookId, title, author, productionYear, fullName, issueDate));
                }
            }
        } catch (SQLException | ClassNotFoundException e) {
            System.out.println("Error loading book data: " + e.getMessage());
        }
    }

    public void setRecords(ObservableList<Record> records) {
        recordList.setAll(records);
    }

}
