module org.example.currencyexchange {
    requires javafx.controls;
    requires javafx.fxml;
    requires org.apache.httpcomponents.core5.httpcore5;
    requires org.apache.httpcomponents.client5.httpclient5;
    requires org.json;


    opens org.example.currencyexchange to javafx.fxml;
    exports org.example.currencyexchange;
}