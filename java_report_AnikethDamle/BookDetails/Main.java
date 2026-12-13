package BookDetails;

import java.util.Scanner;

class Book {
    // Instance members
    int bookId;
    String title;
    String author;
    double price;

    // Static member to track total books created
    static int totalBooks = 0;

    // Constructor to initialize book details
    Book(int bookId, String title, String author, double price) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;
        totalBooks++; // Increment count whenever a new object is created
    }

    // Method to display book details
    void display() {
        System.out.println("ID: " + bookId + " | Title: " + title +
                " | Author: " + author + " | Price: ₹" + price);
    }

    // Overloaded search method 1: Search by Book ID
    static Book search(Book[] books, int searchId) {
        for (Book b : books) {
            if (b.bookId == searchId) {
                return b;
            }
        }
        return null;
    }

    // Overloaded search method 2: Search by Title
    static Book search(Book[] books, String searchTitle) {
        for (Book b : books) {
            if (b.title.equalsIgnoreCase(searchTitle)) {
                return b;
            }
        }
        return null;
    }

    // Method accepting another Book object and returning the costlier one
    Book getCostlierBook(Book other) {
        if (this.price >= other.price) {
            return this;
        } else {
            return other;
        }
    }

    // Static method to display total book count
    static void displayTotalBooks() {
        System.out.println("\nTotal number of books created: " + totalBooks);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Creating multiple Book objects using the constructor
        Book[] library = new Book[3];
        library[0] = new Book(101, "Clean Code", "Robert C. Martin", 450.0);
        library[1] = new Book(102, "Effective Java", "Joshua Bloch", 620.0);
        library[2] = new Book(103, "Head First Java", "Kathy Sierra", 510.0);

        // 1. Display all books
        System.out.println("--- Library Catalog ---");
        for (Book b : library) {
            b.display();
        }

        // 2. Display static counter
        Book.displayTotalBooks();

        // 3. Demonstrate overloaded search() by Book ID
        System.out.print("\nEnter Book ID to search: ");
        int idToFind = sc.nextInt();
        sc.nextLine(); // Consume newline
        Book foundById = Book.search(library, idToFind);
        if (foundById != null) {
            System.out.print("Book Found: ");
            foundById.display();
        } else {
            System.out.println("No book found with ID " + idToFind);
        }

        // 4. Demonstrate overloaded search() by Title
        System.out.print("\nEnter Book Title to search: ");
        String titleToFind = sc.nextLine();
        Book foundByTitle = Book.search(library, titleToFind);
        if (foundByTitle != null) {
            System.out.print("Book Found: ");
            foundByTitle.display();
        } else {
            System.out.println("No book found with title \"" + titleToFind + "\"");
        }

        // 5. Demonstrate comparing two Book objects to find the costlier one
        System.out.println("\n--- Comparing Book 1 and Book 2 ---");
        Book costlier = library[0].getCostlierBook(library[1]);
        System.out.print("Costlier Book: ");
        costlier.display();

        sc.close();
    }
}
