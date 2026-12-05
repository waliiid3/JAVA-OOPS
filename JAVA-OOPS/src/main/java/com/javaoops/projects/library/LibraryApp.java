package com.javaoops.projects.library;

import java.util.ArrayList;
import java.util.List;

/*
 * MINI PROJECT 2: LIBRARY
 *
 * Concepts used:
 * - Multiple classes and objects
 * - Encapsulation
 * - Composition: Library owns its list of books
 * - ArrayList for storing objects
 */
class Book {
    private final String title;
    private final String author;
    private boolean borrowed;

    Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.borrowed = false;
    }

    public String getTitle() {
        return title;
    }

    public boolean isBorrowed() {
        return borrowed;
    }

    public void borrow() {
        if (borrowed) {
            System.out.println(title + " is already borrowed.");
        } else {
            borrowed = true;
            System.out.println("You borrowed " + title + ".");
        }
    }

    public void returnBook() {
        if (!borrowed) {
            System.out.println(title + " was not borrowed.");
        } else {
            borrowed = false;
            System.out.println("You returned " + title + ".");
        }
    }

    public void show() {
        System.out.println(title + " by " + author
                + (borrowed ? " [Borrowed]" : " [Available]"));
    }
}

class Library {
    private final List<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
    }

    public void showBooks() {
        for (Book book : books) {
            book.show();
        }
    }

    public Book findBook(String title) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                return book;
            }
        }
        return null;
    }
}

public class LibraryApp {
    public static void main(String[] args) {
        Library library = new Library();
        library.addBook(new Book("Clean Code", "Robert C. Martin"));
        library.addBook(new Book("Effective Java", "Joshua Bloch"));

        library.showBooks();

        Book selected = library.findBook("Clean Code");
        if (selected != null) {
            selected.borrow();
        }

        System.out.println("\nUpdated list:");
        library.showBooks();
    }
}
