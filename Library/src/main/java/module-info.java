module org.example.library {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires mysql.connector.j;
    requires jakarta.mail;
    requires protobuf.java;


    opens org.example to javafx.fxml;
    exports org.example;


}