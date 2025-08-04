package org.example;

public class Waitlist {
    private int bookId;
    private String title;
    private String author;
    private int productionYear;
    private String FullName;
    private String email;

    public Waitlist (int bookId, String title, String author, int productionYear, String FullName, String email){
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.productionYear = productionYear;
        this.FullName = FullName;
        this.email = email;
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
    public String getEmail (){
        return email;
    }

}
