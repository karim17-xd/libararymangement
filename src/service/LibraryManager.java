package service;

import model.Book;
import model.LibraryItem;
import model.Magazine;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LibraryManager {
    private final List<LibraryItem> items = new ArrayList<>();
    private int nextId = 1;

    public LibraryManager() {
        addBook("Clean Code", "Robert Martin");
        addMagazine("National Geographic", 12);
    }

    public Book addBook(String title, String author) {
        Book book = new Book(nextId++, title, author);
        items.add(book);
        return book;
    }

    public Magazine addMagazine(String title, int issue) {
        Magazine magazine = new Magazine(nextId++, title, issue);
        items.add(magazine);
        return magazine;
    }

    public List<LibraryItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    public boolean borrowItem(LibraryItem item) {
        if (item == null || item.isBorrowed()) {
            return false;
        }
        item.setBorrowed(true);
        return true;
    }

    public double returnItem(LibraryItem item, int daysLate) {
        if (item == null || !item.isBorrowed()) {
            throw new IllegalStateException("Item is not currently borrowed.");
        }
        double fee = item.calculateLateFee(daysLate);
        item.setBorrowed(false);
        return fee;
    }

    public double calculateLateFee(LibraryItem item, int daysLate) {
        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null.");
        }
        return item.calculateLateFee(daysLate);
    }
}
