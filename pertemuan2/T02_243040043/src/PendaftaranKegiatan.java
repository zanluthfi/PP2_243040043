
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.GridLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public class PendaftaranKegiatan {

    private static final String HALAMAN_FORMULIR = "formulir";
    private static final String HALAMAN_RINGKASAN = "ringkasan";
    private static final String HALAMAN_BANTUAN = "bantuan";

    private static final int UMUR_MIN = 15;
    private static final int UMUR_MAX = 100;
    private static final String POLA_EMAIL
            = "[A-Za-z0-9._%+-]+@[A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)+";
    private static final String PILIH = "-- Pilih kegiatan --";
    private static final String[] DAFTAR_KEGIATAN = {
        PILIH, "Seminar Teknologi", "Workshop Java",
        "Lomba Pemrograman", "Bakti Sosial"
    };

    private final JFrame frame = new JFrame("Pendaftaran Kegiatan");
    private final CardLayout cardLayout = new CardLayout();
    private final JPanel kartuPanel = new JPanel(cardLayout);

    private final JTextField namaField = new JTextField(24);
    private final JTextField emailField = new JTextField(24);
    private final JTextField umurField = new JTextField(24);
    private final JComboBox<String> kegiatanBox = new JComboBox<>(DAFTAR_KEGIATAN);

    private final JLabel ringkasanNama = new JLabel();
    private final JLabel ringkasanEmail = new JLabel();
    private final JLabel ringkasanUmur = new JLabel();
    private final JLabel ringkasanKegiatan = new JLabel();

    // state
    private boolean belumDisimpan = false;

    private void tampilkan() {
        kartuPanel.add(buatFormulir(), HALAMAN_FORMULIR);
        kartuPanel.add(buatRingkasan(), HALAMAN_RINGKASAN);
        kartuPanel.add(buatBantuan(), HALAMAN_BANTUAN);

        // state
        DocumentListener pemantau = new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                belumDisimpan = true;
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                belumDisimpan = true;
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                belumDisimpan = true;
            }
        };
        namaField.getDocument().addDocumentListener(pemantau);
        emailField.getDocument().addDocumentListener(pemantau);
        umurField.getDocument().addDocumentListener(pemantau);
        kegiatanBox.addActionListener(event -> belumDisimpan = true);

        // exit
        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                keluarAplikasi();
            }
        });
        frame.setContentPane(kartuPanel);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    // main
    private JPanel buatFormulir() {
        JPanel fieldPanel = new JPanel(new GridLayout(4, 2, 8, 8));
        fieldPanel.add(new JLabel("Nama:"));
        fieldPanel.add(namaField);
        fieldPanel.add(new JLabel("Email:"));
        fieldPanel.add(emailField);
        fieldPanel.add(new JLabel("Umur (15-100):"));
        fieldPanel.add(umurField);
        fieldPanel.add(new JLabel("Kegiatan:"));
        fieldPanel.add(kegiatanBox);

        JButton simpanButton = new JButton("Simpan/Tampilkan");
        simpanButton.addActionListener(event -> simpanData());
        JButton resetButton = new JButton("Reset");
        resetButton.addActionListener(event -> resetFormulir());
        JButton bantuanButton = new JButton("Bantuan");
        bantuanButton.addActionListener(event -> tampilkanHalaman(HALAMAN_BANTUAN));
        JButton keluarButton = new JButton("Keluar");
        keluarButton.addActionListener(event -> keluarAplikasi());

        JPanel tombolPanel = new JPanel(new GridLayout(1, 4, 8, 8));
        tombolPanel.add(simpanButton);
        tombolPanel.add(resetButton);
        tombolPanel.add(bantuanButton);
        tombolPanel.add(keluarButton);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        panel.add(new JLabel("Formulir Pendaftaran Kegiatan"), BorderLayout.NORTH);
        panel.add(fieldPanel, BorderLayout.CENTER);
        panel.add(tombolPanel, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel buatRingkasan() {
        JPanel isiPanel = new JPanel(new GridLayout(4, 2, 8, 8));
        isiPanel.add(new JLabel("Nama:"));
        isiPanel.add(ringkasanNama);
        isiPanel.add(new JLabel("Email:"));
        isiPanel.add(ringkasanEmail);
        isiPanel.add(new JLabel("Umur:"));
        isiPanel.add(ringkasanUmur);
        isiPanel.add(new JLabel("Kegiatan:"));
        isiPanel.add(ringkasanKegiatan);

        JButton kembaliButton = new JButton("Kembali");
        kembaliButton.addActionListener(event -> tampilkanHalaman(HALAMAN_FORMULIR));
        JButton keluarButton = new JButton("Keluar");
        keluarButton.addActionListener(event -> keluarAplikasi());

        JPanel tombolPanel = new JPanel(new GridLayout(1, 2, 8, 8));
        tombolPanel.add(kembaliButton);
        tombolPanel.add(keluarButton);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        panel.add(new JLabel("Ringkasan Pendaftaran"), BorderLayout.NORTH);
        panel.add(isiPanel, BorderLayout.CENTER);
        panel.add(tombolPanel, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel buatBantuan() {
        JTextArea teks = new JTextArea(
                """
                1. Isi nama, email, umur (15-100), dan pilih kegiatan.
                2. Klik Simpan/Tampilkan untuk melihat ringkasan.
                3. Klik Reset untuk mengosongkan formulir.
                4. Klik Kembali untuk ke formulir; isian tetap ada.
                5. Klik Keluar untuk menutup aplikasi.
                """);
        teks.setEditable(false);
        teks.setOpaque(false);

        JButton kembaliButton = new JButton("Kembali");
        kembaliButton.addActionListener(event -> tampilkanHalaman(HALAMAN_FORMULIR));

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        panel.add(new JLabel("Bantuan"), BorderLayout.NORTH);
        panel.add(teks, BorderLayout.CENTER);
        panel.add(kembaliButton, BorderLayout.SOUTH);
        return panel;
    }

    // switch halaman
    private void tampilkanHalaman(String nama) {
        cardLayout.show(kartuPanel, nama);
    }

    private void simpanData() {
        String nama = namaField.getText().trim();
        String email = emailField.getText().trim();
        String teksUmur = umurField.getText().trim();

        if (nama.isEmpty()) {
            tampilkanKesalahan("Nama wajib diisi.", namaField);
            return;
        }

        if (email.isEmpty()) {
            tampilkanKesalahan("Email wajib diisi. Contoh: nama@contoh.com.", emailField);
            return;
        }

        if (!email.matches(POLA_EMAIL)) {
            tampilkanKesalahan(
                    "Format email tidak valid. Contoh: nama@contoh.com.",
                    emailField);
            return;
        }

        if (teksUmur.isEmpty()) {
            tampilkanKesalahan("Umur wajib diisi. Contoh: 20.", umurField);
            return;
        }

        final int umur;

        try {
            umur = Integer.parseInt(teksUmur);
        } catch (NumberFormatException e) {
            tampilkanKesalahan(
                    "Umur harus bilangan bulat (angka saja, tanpa huruf atau desimal).",
                    umurField);
            return;
        }

        if (umur < UMUR_MIN || umur > UMUR_MAX) {
            tampilkanKesalahan("Umur harus antara " + UMUR_MIN + " dan "
                    + UMUR_MAX + ".", umurField);
            return;
        }

        if (kegiatanBox.getSelectedIndex() == 0) {
            tampilkanKesalahan("Pilih salah satu kegiatan.", kegiatanBox);
            return;
        }

        ringkasanNama.setText(nama);
        ringkasanEmail.setText(email);
        ringkasanUmur.setText(String.valueOf(umur));
        ringkasanKegiatan.setText((String) kegiatanBox.getSelectedItem());
        belumDisimpan = false;
        tampilkanHalaman(HALAMAN_RINGKASAN);
    }

    private void resetFormulir() {
        namaField.setText("");
        emailField.setText("");
        umurField.setText("");
        kegiatanBox.setSelectedIndex(0);
        belumDisimpan = false;
        namaField.requestFocusInWindow();
    }

    private void keluarAplikasi() {
        if (belumDisimpan) {
            Object[] pilihan = {"Keluar", "Batal"};
            int hasil = JOptionPane.showOptionDialog(frame,
                    "Ada perubahan yang belum disimpan. Tetap keluar?",
                    "Konfirmasi keluar", JOptionPane.DEFAULT_OPTION,
                    JOptionPane.WARNING_MESSAGE, null, pilihan, pilihan[1]);
            if (hasil != 0) {
                return;
            }
        }
        frame.dispose();
    }

    private void tampilkanKesalahan(String pesan, JComponent kontrol) {
        JOptionPane.showMessageDialog(frame, pesan,
                "Perbaiki input", JOptionPane.WARNING_MESSAGE);
        kontrol.requestFocusInWindow();
        if (kontrol instanceof JTextField jTextField) {
            jTextField.selectAll();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PendaftaranKegiatan().tampilkan());
    }
}
