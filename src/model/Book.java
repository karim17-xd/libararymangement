package model;

public class Book extends LibraryItem {
    private static final double LATE_FEE_PER_DAY = 2.0;
    private final String author;

    public Book(int id, String title, String author) {
        super(id, title);
        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Author cannot be empty.");
        }
        this.author = author.trim();
    }

    public String getAuthor() {
        return author;
    }

    @Override
    public String getDetails() {
        return "[Book] #" + getId() + " | " + getTitle() + " | " + author + " | " + getStatus();
    }

    @Override
    public double calculateLateFee(int days) {
        if (days < 0) {
            throw new IllegalArgumentException("Days late cannot be negative.");
        }
        return days * LATE_FEE_PER_DAY;
    }
}
