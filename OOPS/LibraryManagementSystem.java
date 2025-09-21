package OOPS;

import java.util.ArrayList;

class Library {
    ArrayList<String> books;

    Library() {
        books = new ArrayList<>();
    }

    void addBook(String book) {
        books.add(book);
        System.out.println(book + " Book has been added successfully.");
    }

    void showAvailableBooks() {
        System.out.println("Available Books:");
        for (String book : books) {
            System.out.println("* " + book);
        }
    }

    void issueBook(String book) {
        if (books.contains(book)) {
            books.remove(book);
            System.out.println(book + " has been issued successfully.");
        } else {
            System.out.println(book + " is not available.");
        }
    }

    void returnBook(String book) {
        addBook(book);
    }
}

public class LibraryManagementSystem {
    public static void main(String[] args) {
        Library library = new Library();
        library.addBook("Think and Grow Rich");
        library.addBook("Data Structure and Algorithms");
        library.addBook("Core Java with Data Structure");
        library.addBook("Full Stack Web Development");
        library.addBook("Data Science & Machine Learning");

        library.showAvailableBooks();

        library.issueBook("Core Java with Data Structure");
        library.showAvailableBooks();

        library.returnBook("Core Java with Data Structure");
        library.showAvailableBooks();
    }
}
