package Project;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner scanner = new Scanner(System.in);



        while (true) {
            System.out.println("\nLibrary Management system");
            System.out.println("1.  Add a new book");
            System.out.println("2.  Search for a book");
            System.out.println("3.  Borrow a  book");
            System.out.println("4.  Return a  book");
            System.out.println("5. View the waitlist of a Book");
            System.out.println("6. Exit");


            System.out.println("Choose an option ;");
            try {
                int choice = scanner.nextInt();
                scanner.nextLine();
                switch (choice) {

                    case 1:
                        System.out.println("Enter the title of the book");
                        String title = scanner.nextLine();
                        System.out.println("Enter the name of the author");
                        String author = scanner.nextLine();
                        library.addBook(title, author);
                        System.out.println("Book added successfully");
                        break;

                    case 2:
                        System.out.println("Enter the title or author to search");
                        String query = scanner.nextLine();
                        List<Book> results = library.searchBooks(query);
                        if (results.isEmpty()) {
                            System.out.println("No books found");
                        } else {
                            for (Book book : results) {
                                System.out.println("Title " + book.title + " Author " + book.author +
                                        " is Available"
                                );
                            }
                        }
                        break;

                    case 3:
                        System.out.println("Enter the tile of the book to borrow");
                        String borrowTitle = scanner.nextLine();
                        System.out.println("Enter your username");
                        String user = scanner.nextLine();
                        if (library.borrowBook(borrowTitle, user)) {
                            System.out.println("You have successfully borrowed the book");
                        } else {
                            System.out.println("Book is not available " +
                                    "You have been successfully added to the waitlist"
                            );
                        }
                        break;

                    case 4:
                        System.out.println("Enter the tile of book to return");
                        String returnTitle = scanner.nextLine();
                        library.returnBook(returnTitle);
                        System.out.println("Book returned successfully");
                        break;

                    case 5:
                        System.out.println("Enter the title of the book to view its waitlist");
                        String waitlistTitle = scanner.nextLine().trim();
                        library.viewWaitlist(waitlistTitle);
                        break;


                    case 6:
                        System.out.println("Exiting the system");
                        scanner.close();
                        return;

                    default:
                        System.out.println("invalid input.. Try again");
                }

            }
            catch(InputMismatchException inputMismatchException){
                System.out.println("Invalid input!!!! Please a number from 1 to 5");
                scanner.nextLine();

            }

        }



    }
}
