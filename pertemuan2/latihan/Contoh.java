package pertemuan2.latihan;

import java.awt.BorderLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class Contoh {

    private int JumlahKlik = 0;

    private void tampilan() {
        JFrame frame = new JFrame("Contoh");
        JLabel label = new JLabel("Tekan Tombol Ini");
        JButton tombol = new JButton("Klik Saya");

        tombol.addActionListener(event -> {
            JumlahKlik++;
            label.setText("Jumlah Klik: " + JumlahKlik);
        });

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panel.add(label, BorderLayout.CENTER);
        panel.add(tombol, BorderLayout.SOUTH);

        frame.add(panel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
        frame.setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Contoh().tampilan();
        });
    }
}
