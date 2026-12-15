package model;

public abstract class LibraryItem {
    private final int id;
    private final String title;
    private boolean borrowed;

    public LibraryItem(int id, String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty.");
        }
        this.id = id;
        this.title = title.trim();
        this.borrowed = false;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public boolean isBorrowed() {
        return borrowed;
    }

    public void setBorrowed(boolean borrowed) {
        this.borrowed = borrowed;
    }

    public String getStatus() {
        return borrowed ? "Borrowed" : "Available";
    }

    public abstract String getDetails();

    public abstract double calculateLateFee(int days);

    @Override
    public String toString() {
        return getDetails();
    }
}
