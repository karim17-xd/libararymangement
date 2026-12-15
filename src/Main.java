import service.LibraryManager;
import ui.LibraryGUI;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            LibraryManager manager = new LibraryManager();
            LibraryGUI gui = new LibraryGUI(manager);
            gui.setVisible(true);
        });
    }
}
