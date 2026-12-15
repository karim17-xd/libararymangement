package model;

public class Magazine extends LibraryItem {
    private static final double LATE_FEE_PER_DAY = 1.0;
    private final int issue;

    public Magazine(int id, String title, int issue) {
        super(id, title);
        if (issue <= 0) {
            throw new IllegalArgumentException("Issue number must be positive.");
        }
        this.issue = issue;
    }

    public int getIssue() {
        return issue;
    }

    @Override
    public String getDetails() {
        return "[Magazine] #" + getId() + " | " + getTitle() + " | Issue " + issue + " | " + getStatus();
    }

    @Override
    public double calculateLateFee(int days) {
        if (days < 0) {
            throw new IllegalArgumentException("Days late cannot be negative.");
        }
        return days * LATE_FEE_PER_DAY;
    }
}
