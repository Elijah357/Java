package org.example;

import java.sql.Timestamp;

public class Book {
    private int bookId;
    private String title;
    private String author;
    private int productionYear;
    private Timestamp dateAdded;

    public Book (int bookId, String title, String author, int productionYear, Timestamp dateAdded){
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.productionYear = productionYear;
        this.dateAdded = dateAdded;
    }

    public int getBookId(){
        return bookId;
    }
    public String getTitle(){
        return title;
    }
    public String getAuthor(){
        return author;
    }
    public int getProductionYear(){
        return productionYear;
    }
    public Timestamp getDateAdded(){
        return dateAdded;
    }
}
