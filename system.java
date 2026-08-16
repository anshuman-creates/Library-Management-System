import java.util.ArrayList;
import java.util.List;

// Class demonstrating OOPs concept (Encapsulation & Objects)
class Book {
    private String title;
    private String author;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    public String getDetails() {
        return "Book: " + title + " | Author: " + author;
    }
}

class Library {
    private List<Book> collection;

    public Library() {
        collection = new ArrayList<>();
    }

    public void addBook(Book book) {
        collection.add(book);
        System.out.println("Added: " + book.getDetails());
    }

    public void showAllBooks() {
        System.out.println("\n--- Library Collection ---");
        for (Book book : collection) {
            System.out.println(book.getDetails());
        }
    }
}

public class LibrarySystem {
    public static void main(String[] args) {
        Library myLibrary = new Library();
        
        Book book1 = new Book("Java: The Complete Reference", "Herbert Schildt");
        Book book2 = new Book("Clean Code", "Robert C. Martin");
        
        myLibrary.addBook(book1);
        myLibrary.addBook(book2);
        
        myLibrary.showAllBooks();
    }
}
