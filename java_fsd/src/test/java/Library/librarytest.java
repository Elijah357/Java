package Library;

import Project.Book;
import Project.Library;
import org.junit.Assert;
import org.junit.Test;

import java.util.List;

public class librarytest {

    @Test
    public void testAddBook () {
        Library library = new Library();
        library.addBook("Harrypotter", "John");

        List<Book> results = library.searchBooks("Harrypotter");
        Assert.assertEquals(1,results.size());
        Assert.assertEquals("John", results.get(0).author);
    }


    @Test
    public void testBorrowBook () {
        Library library = new Library();
        library.addBook("The Great Gatsby","F. Scott Fitzgerald");

        boolean result = library.borrowBook("The Great Gatsby", "User 1");
        Assert.assertTrue(result);

        boolean secondBorrow = library.borrowBook("The Great Gatsby", "User 2");
        Assert.assertFalse(secondBorrow);
    }


    @Test
    public void testReturnBook () {
        Library library = new Library();
        library.addBook("The Great Gatsby","F. Scott Fitzgerald");

        boolean result = library.borrowBook("The Great Gatsby", "User 1");
        library.returnBook("The Great Gatsby");
        Assert.assertTrue(result);

        List<Book> searchedBooks = library.searchBooks("The Great Gatsby");
        Assert.assertFalse(searchedBooks.isEmpty());
        Assert.assertTrue(searchedBooks.get(0).isLoop);




    }
}
