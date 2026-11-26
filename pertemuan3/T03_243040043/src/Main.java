
import java.awt.*;
import javax.swing.*;

public class Main {

    private final BarangTabelModel model = new BarangTabelModel();
    private final JTable tabel = new JTable(model);

    private final JTextField txtKode = new JTextField();
    private final JTextField txtNama = new JTextField();
    private final JComboBox<String> cmbKategori = new JComboBox<>(
            new String[]{"Elektronik", "Furniture", "Pakaian", "Makanan", "Minuman"}
    );
    private final JTextField txtJumlah = new JTextField();
    private final JTextField txtHarga = new JTextField();

    private void tampil() {
        isiDataContoh();
        tabel.setAutoCreateRowSorter(true);
        tabel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabel.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) isiFormDariBaris();
        });

        JPanel form = new JPanel(new GridLayout(5, 2, 6, 6));
        form.add(new JLabel("Kode:"));
        form.add(txtKode);
        form.add(new JLabel("Nama:"));
        form.add(txtNama);
        form.add(new JLabel("Kategori:"));
        form.add(cmbKategori);
        form.add(new JLabel("Jumlah:"));
        form.add(txtJumlah);
        form.add(new JLabel("Harga:"));
        form.add(txtHarga);

        JButton btnTambah = new JButton("Tambah");
        JButton btnUbah = new JButton("Ubah");
        JButton btnHapus = new JButton("Hapus");
        JButton btnBersihkan = new JButton("Bersihkan");
        JPanel tombol = new JPanel(new FlowLayout());
        tombol.add(btnTambah);
        tombol.add(btnUbah);
        tombol.add(btnHapus);
        tombol.add(btnBersihkan);

        btnTambah.addActionListener(e -> tambah());
        btnBersihkan.addActionListener(e -> bersihkan());
        btnUbah.addActionListener(e -> ubah());
        btnHapus.addActionListener(e -> hapus());

        JPanel atas = new JPanel(new BorderLayout());
        atas.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        atas.add(form, BorderLayout.CENTER);
        atas.add(tombol, BorderLayout.SOUTH);

        JFrame frame = new JFrame("Inventaris Barang");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(atas, BorderLayout.NORTH);
        frame.add(new JScrollPane(tabel), BorderLayout.CENTER);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void tambah() {
        Barang b = bacaForm(true);
        if (b == null) {
            return;
        }
        model.tambahBarang(b);
        bersihkan();
        info("Barang berhasil ditambahkan.");
    }

    private void bersihkan() {
        tabel.clearSelection();
        txtKode.setText("");
        txtNama.setText("");
        cmbKategori.setSelectedIndex(0);
        txtJumlah.setText("");
        txtHarga.setText("");
    }

    private void ubah() {
        int baris = baarisModelTerpilih();
        if (baris < 0) {
            pesan("Pilih barang yang akan diubah.");
            return;
        }
        Barang b = bacaForm(false);
        if (b == null) {
            return;
        }
        model.ubahBarang(baris, b);
        info("Barang berhasil diubah.");
    }

    private void hapus() {
        int baris = baarisModelTerpilih();
        if (baris < 0) {
            pesan("Pilih barang yang akan dihapus.");
            return;
        }
        int ok = JOptionPane.showConfirmDialog(null, "Apakah Anda yakin ingin menghapus barang ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (ok != JOptionPane.YES_OPTION) {
            return;
        }
        model.hapusBarang(baris);
        bersihkan();
        info("Barang berhasil dihapus.");
    }

    private int baarisModelTerpilih() {
        int barisView = tabel.getSelectedRow();
        if (barisView < 0) {
            return -1;
        }
        return tabel.convertRowIndexToModel(barisView);
    }

    private void isiFormDariBaris() {
        int baris = baarisModelTerpilih();
        if (baris < 0) {
            return;
        }
        Barang b = model.getBarang(baris);
        txtKode.setText(b.getKode());
        txtNama.setText(b.getNama());
        cmbKategori.setSelectedItem(b.getKategori());
        txtJumlah.setText(String.valueOf(b.getJumlah()));
        txtHarga.setText(String.valueOf(b.getHarga()));
    }   

    private Barang bacaForm(boolean cekDuplikat) {
        String kode = txtKode.getText().trim();
        String nama = txtNama.getText().trim();
        if (kode.isEmpty()) {
            pesan("Kode barang tidak boleh kosong.");
            return null;
        }
        if (cekDuplikat && model.kodeSudahAda(kode)) {
            pesan("Kode barang sudah ada.");
            return null;
        }
        if (nama.isEmpty()) {
            pesan("Nama barang tidak boleh kosong.");
            return null;
        }

        int jumlah;
        try { jumlah = Integer.parseInt(txtJumlah.getText().trim()); }
        catch (NumberFormatException ex) {
            pesan("Jumlah harus berupa angka.");
            return null;
        }
        if (jumlah < 0) {
            pesan("Jumlah tidak boleh negatif.");
            return null;
        }
        
        double harga;
        try { harga = Double.parseDouble(txtHarga.getText().trim()); }
        catch (NumberFormatException ex) {
            pesan("Harga harus berupa angka.");
            return null;
        }
        if (Double.isNaN(harga) || Double.isInfinite(harga) || harga < 0) {
            pesan("Harga tidak boleh negatif.");
            return null;
        }
        return new Barang(kode, nama, (String) cmbKategori.getSelectedItem(), jumlah, harga);
    }

    private void pesan(String teks) {
        JOptionPane.showMessageDialog(null, teks, "Peringatan", JOptionPane.WARNING_MESSAGE);
    }

    private void info(String teks) {
        JOptionPane.showMessageDialog(null, teks, "Informasi", JOptionPane.INFORMATION_MESSAGE);
    }

    private void isiDataContoh() {
        model.tambahBarang(new Barang("B001", "Laptop", "Elektronik", 10, 15000000));
        model.tambahBarang(new Barang("B002", "Kursi", "Furniture", 20, 500000));
        model.tambahBarang(new Barang("B003", "Meja", "Furniture", 15, 750000));
        model.tambahBarang(new Barang("B004", "Printer", "Elektronik", 5, 2000000));
        model.tambahBarang(new Barang("B005", "Lampu", "Elektronik", 30, 100000));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().tampil());
    }
}
