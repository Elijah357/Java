package org.example;

import java.sql.Date;
import java.sql.Timestamp;

public class Return {
    private int bookId;
    private String title;
    private String author;
    private int productionYear;
    private String FullName;
    private Timestamp returnDate;


    public Return (int bookId, String title, String author, int productionYear, String FullName, Timestamp returnDate){
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.productionYear = productionYear;
        this.FullName = FullName;
        this.returnDate = returnDate;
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
    public String getFullName(){
        return FullName;
    }
    public Timestamp getReturnDate(){
        return returnDate;
    }
}
