package t04;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        // GUI dijalankan lewat Event Dispatch Thread
        SwingUtilities.invokeLater(() -> new FormBarang().setVisible(true));
    }
}
