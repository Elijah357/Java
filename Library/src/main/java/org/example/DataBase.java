package org.example;

import java.sql.*;

public class DataBase {

    public static Connection getConnection() throws ClassNotFoundException, SQLException  {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection("jdbc:mysql://localhost:3306/library?autoReconnect=true&useSSL=false", "root", "Elite55<i>");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }





}

