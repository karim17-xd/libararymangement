package ui;

import model.LibraryItem;
import service.LibraryManager;

import javax.swing.*;
import java.awt.*;

public class LibraryGUI extends JFrame {
    private final LibraryManager manager;
    private final DefaultListModel<LibraryItem> listModel = new DefaultListModel<>();
    private final JList<LibraryItem> itemList = new JList<>(listModel);

    public LibraryGUI(LibraryManager manager) {
        super("Library Management System");
        this.manager = manager;

        setSize(750, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        itemList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        add(new JScrollPane(itemList), BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new GridLayout(5, 1, 5, 5));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        JButton addBookBtn = new JButton("Add Book");
        addBookBtn.addActionListener(e -> handleAddBook());

        JButton addMagazineBtn = new JButton("Add Magazine");
        addMagazineBtn.addActionListener(e -> handleAddMagazine());

        JButton borrowBtn = new JButton("Borrow");
        borrowBtn.addActionListener(e -> handleBorrow());

        JButton returnBtn = new JButton("Return");
        returnBtn.addActionListener(e -> handleReturn());

        JButton feeBtn = new JButton("Late Fee");
        feeBtn.addActionListener(e -> handleLateFee());

        buttonPanel.add(addBookBtn);
        buttonPanel.add(addMagazineBtn);
        buttonPanel.add(borrowBtn);
        buttonPanel.add(returnBtn);
        buttonPanel.add(feeBtn);

        add(buttonPanel, BorderLayout.EAST);

        for (LibraryItem item : manager.getItems()) {
            listModel.addElement(item);
        }
    }

    private void handleAddBook() {
        String title = JOptionPane.showInputDialog(this, "Book title:");
        if (title == null) return;
        if (title.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Book title cannot be empty!");
            return;
        }

        String author = JOptionPane.showInputDialog(this, "Author:");
        if (author == null) return;
        if (author.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Author cannot be empty!");
            return;
        }

        LibraryItem book = manager.addBook(title, author);
        listModel.addElement(book);
    }

    private void handleAddMagazine() {
        String title = JOptionPane.showInputDialog(this, "Magazine title:");
        if (title == null) return;
        if (title.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Magazine title cannot be empty!");
            return;
        }

        String issueInput = JOptionPane.showInputDialog(this, "Issue number:");
        if (issueInput == null) return;

        try {
            int issue = Integer.parseInt(issueInput.trim());
            LibraryItem magazine = manager.addMagazine(title, issue);
            listModel.addElement(magazine);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, "Invalid issue number! Please enter a positive integer.");
        }
    }

    private LibraryItem getSelectedItem() {
        LibraryItem item = itemList.getSelectedValue();
        if (item == null) {
            JOptionPane.showMessageDialog(this, "Please select an item first!");
        }
        return item;
    }

    private Integer askDaysLate() {
        String input = JOptionPane.showInputDialog(this, "Days late?");
        if (input == null) return null;

        try {
            int days = Integer.parseInt(input.trim());
            if (days < 0) {
                JOptionPane.showMessageDialog(this, "Days late cannot be negative!");
                return null;
            }
            return days;
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid number of days!");
            return null;
        }
    }

    private void handleBorrow() {
        LibraryItem item = getSelectedItem();
        if (item == null) return;

        if (!manager.borrowItem(item)) {
            JOptionPane.showMessageDialog(this, "Already borrowed!");
        } else {
            itemList.repaint();
        }
    }

    private void handleReturn() {
        LibraryItem item = getSelectedItem();
        if (item == null) return;

        if (!item.isBorrowed()) {
            JOptionPane.showMessageDialog(this, "This item is not currently borrowed!");
            return;
        }

        Integer days = askDaysLate();
        if (days == null) return;

        double fee = manager.returnItem(item, days);
        itemList.repaint();
        JOptionPane.showMessageDialog(this, "Returned successfully.\nLate Fee: " + fee + " EGP");
    }

    private void handleLateFee() {
        LibraryItem item = getSelectedItem();
        if (item == null) return;

        Integer days = askDaysLate();
        if (days == null) return;

        double fee = manager.calculateLateFee(item, days);
        JOptionPane.showMessageDialog(this, "Late Fee: " + fee + " EGP");
    }
}
