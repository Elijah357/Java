package Project;

import java.util.*;

public class Library {
    private ArrayList<Book> books;
    private Map<Book, Queue<String>> waitlist;
    boolean bookFound;


    public Library () {
        books = new ArrayList<>();
        waitlist = new HashMap<>();
    }



    public void addBook (String title, String author) {
        Book book = new Book(title,author);
        books.add(book);
        waitlist.put(book, new LinkedList<>());
    }


    public List<Book> searchBooks (String query) {
        List<Book> results = new ArrayList<>();
        for (Book book : books) {
            if (book.title.equalsIgnoreCase(query) || book.author.equalsIgnoreCase(query)) {
                results.add(book);
            }
        }
        return results;
    }

    public boolean borrowBook(String tile, String user) {
        for (Book book : books) {
            if (book.title.equalsIgnoreCase(tile)){
                if (book.isLoop) {
                    book.isLoop = false;
                    return true;
                }
                else {
                    waitlist.get(book).offer(user);
                    return false;
                }
            }
        }
        return false;
    }

    public void returnBook (String title) {
        for (Book book : books) {
            if (book.title.equalsIgnoreCase(title)) {
                book.isLoop = true;
                if (!waitlist.get(book).isEmpty()){
                    String nextUser = waitlist.get(book).poll();
                    System.out.println("Notifying " + nextUser + "  that the book " + title + "  is now available");
                    book.isLoop = false;
                }
            }
        }
    }

    public void viewWaitlist (String title) {
        bookFound = false;

        for (Book book : books) {
            if (book.title.equalsIgnoreCase(title)) {
                bookFound = true;
                Queue<String> waitlistForBook = waitlist.get(book);

                if (waitlistForBook == null || waitlistForBook.isEmpty()){
                    System.out.println("No one is on the waitlist");
                }
                else {
                    System.out.println("Waitlist For The Book  : " + book.title + " ;");
                    for (String user : waitlistForBook){
                        System.out.println(user);
                    }
                    return;
                }
            }
        }
        if (!bookFound) {
            System.out.println("Book not found in the library");
        }
    }

}
