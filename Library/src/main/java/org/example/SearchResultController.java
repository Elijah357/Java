package org.example;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableRow;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;


import java.io.IOException;
import java.net.URL;
import java.sql.*;
import java.util.ResourceBundle;

public class SearchResultController implements Initializable {


    @FXML
    private TableColumn<Book, Integer> bookIdColumn;

    @FXML
    private TableColumn<Book, String> titleColumn;

    @FXML
    private TableColumn<Book, String> authorColumn;

    @FXML
    private TableColumn<Book, Integer> productionYearColumn;

    @FXML
    private TableView<Book> searchResultsTable;

    private ObservableList<Book>  searchlist = FXCollections.observableArrayList();


    private String searchTitle;

    public void setSearchTitle(String title) {
        this.searchTitle = title;
        loadSearchResults();
    }

    private void loadSearchResults() {
        searchlist.clear();

        String searchQuery = "SELECT * FROM book WHERE title LIKE ?";
        try (Connection connection = DataBase.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(searchQuery)) {
            preparedStatement.setString(1, "%" + searchTitle + "%");
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                int bookId = resultSet.getInt("bookId");
                String title = resultSet.getString("title");
                String author = resultSet.getString("author");
                int productionYear = resultSet.getInt("productionYear");
                Timestamp dateAdded = resultSet.getTimestamp("dateAdded");
                searchlist.add(new Book(bookId, title, author, productionYear, dateAdded));
            }
            searchResultsTable.setItems(searchlist);
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    private void openIssuePopup(Book selectedBook) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("IssuePopup.fxml"));
            Parent root = loader.load();

            IssuePopupController popupController = loader.getController();
            popupController.setBookDetails(selectedBook.getTitle(), selectedBook.getAuthor(), selectedBook.getProductionYear());

            Stage popupStage = new Stage();
            popupStage.setTitle("Issue Book");
            popupStage.setScene(new Scene(root));
            popupStage.showAndWait();
            loadSearchResults();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        bookIdColumn.setCellValueFactory(new PropertyValueFactory<>("bookId"));
        titleColumn.setCellValueFactory(new PropertyValueFactory<>("title"));
        authorColumn.setCellValueFactory(new PropertyValueFactory<>("author"));
        productionYearColumn.setCellValueFactory(new PropertyValueFactory<>("productionYear"));





        searchResultsTable.setRowFactory(tv -> {
            TableRow<Book> row = new TableRow<>();
            row.setOnMouseClicked(event -> {
                if (!row.isEmpty() && event.getClickCount() == 1) {
                    Book selectedBook = row.getItem();
                    openIssuePopup(selectedBook);
                }
            });
            return row;
        });
    }


    }

