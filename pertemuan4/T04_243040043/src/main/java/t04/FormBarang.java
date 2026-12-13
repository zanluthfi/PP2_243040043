package t04;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.sql.SQLException;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class FormBarang extends JFrame {

    private final BarangDao dao = new BarangDao();

    private final JTextField tfKode = new JTextField(10);
    private final JTextField tfNama = new JTextField(20);
    private final JTextField tfStok = new JTextField(10);
    private final JTextField tfHarga = new JTextField(10);
    private final JTextField tfCari = new JTextField(15);
    private final JLabel lblStatus = new JLabel(" ");

    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"Kode", "Nama", "Stok", "Harga"}, 0) {
        @Override
        public boolean isCellEditable(int row, int col) {
            return false;
        }
    };
    private final JTable tabel = new JTable(model);

    public FormBarang() {
        super("Data Barang (JDBC)");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(5, 5));

        // atas: pencarian
        JPanel atas = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnCari = new JButton("Cari");
        JButton btnSemua = new JButton("Tampilkan Semua");
        atas.add(new JLabel("Kode/Nama:"));
        atas.add(tfCari);
        atas.add(btnCari);
        atas.add(btnSemua);
        atas.add(lblStatus);
        add(atas, BorderLayout.NORTH);

        // tengah: tabel
        add(new JScrollPane(tabel), BorderLayout.CENTER);

        // bawah: form + tombol
        JPanel form = new JPanel(new GridLayout(4, 2, 5, 5));
        form.add(new JLabel("Kode"));
        form.add(tfKode);
        form.add(new JLabel("Nama"));
        form.add(tfNama);
        form.add(new JLabel("Stok"));
        form.add(tfStok);
        form.add(new JLabel("Harga"));
        form.add(tfHarga);

        JPanel tombol = new JPanel(new FlowLayout());
        JButton btnTambah = new JButton("Tambah");
        JButton btnUbah = new JButton("Ubah");
        JButton btnHapus = new JButton("Hapus");
        JButton btnBersih = new JButton("Bersihkan");
        tombol.add(btnTambah);
        tombol.add(btnUbah);
        tombol.add(btnHapus);
        tombol.add(btnBersih);

        JPanel bawah = new JPanel(new BorderLayout(5, 5));
        bawah.add(form, BorderLayout.CENTER);
        bawah.add(tombol, BorderLayout.SOUTH);
        add(bawah, BorderLayout.SOUTH);

        // aksi tombol
        btnTambah.addActionListener(e -> tambah());
        btnUbah.addActionListener(e -> ubah());
        btnHapus.addActionListener(e -> hapus());
        btnBersih.addActionListener(e -> bersihkan());
        btnCari.addActionListener(e -> cari());
        btnSemua.addActionListener(e -> {
            tfCari.setText("");
            muat();
        });

        // klik baris tabel -> isi form
        tabel.getSelectionModel().addListSelectionListener(e -> {
            int i = tabel.getSelectedRow();
            if (!e.getValueIsAdjusting() && i >= 0) {
                tfKode.setText(String.valueOf(model.getValueAt(i, 0)));
                tfNama.setText(String.valueOf(model.getValueAt(i, 1)));
                tfStok.setText(String.valueOf(model.getValueAt(i, 2)));
                tfHarga.setText(String.valueOf(model.getValueAt(i, 3)));
            }
        });

        setSize(600, 480);
        setLocationRelativeTo(null);
        muat();
    }

    // ---------- operasi ----------
    private void muat() {
        try {
            tampil(dao.semua());
        } catch (SQLException | IllegalStateException e) {
            model.setRowCount(0);
            gagal("memuat data", e);
        }
    }

    private void cari() {
        try {
            tampil(dao.cari(tfCari.getText().trim()));
        } catch (SQLException | IllegalStateException e) {
            gagal("mencari data", e);
        }
    }

    private void tambah() {
        Barang b = bacaForm();
        if (b == null) {
            return;
        }
        try {
            dao.tambah(b);
            JOptionPane.showMessageDialog(this, "Data berhasil ditambahkan.");
            bersihkan();
            muat();
        } catch (SQLException | IllegalStateException e) {
            gagal("menambah data", e);
        }
    }

    private void ubah() {
        Barang b = bacaForm();
        if (b == null) {
            return;
        }
        try {
            int n = dao.ubah(b);
            if (n == 0) {
                JOptionPane.showMessageDialog(this,
                        "Kode " + b.kode + " tidak ditemukan, tidak ada yang diubah.",
                        "Peringatan", JOptionPane.WARNING_MESSAGE);
                return;
            }
            JOptionPane.showMessageDialog(this, "Data berhasil diubah.");
            muat();
        } catch (SQLException | IllegalStateException e) {
            gagal("mengubah data", e);
        }
    }

    private void hapus() {
        String kode = tfKode.getText().trim();
        if (kode.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Pilih baris atau isi kode dulu.",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int ok = JOptionPane.showConfirmDialog(this,
                "Hapus barang dengan kode " + kode + "?", "Konfirmasi",
                JOptionPane.YES_NO_OPTION);
        if (ok != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            int n = dao.hapus(kode);
            if (n == 0) {
                JOptionPane.showMessageDialog(this,
                        "Kode " + kode + " tidak ditemukan, tidak ada yang dihapus.",
                        "Peringatan", JOptionPane.WARNING_MESSAGE);
                return;
            }
            JOptionPane.showMessageDialog(this, "Data berhasil dihapus.");
            bersihkan();
            muat();
        } catch (SQLException | IllegalStateException e) {
            gagal("menghapus data", e);
        }
    }

    // ---------- bantu ----------
    private void tampil(List<Barang> daftar) {
        model.setRowCount(0);
        for (Barang b : daftar) {
            model.addRow(new Object[]{b.kode, b.nama, b.stok, b.harga});
        }
        lblStatus.setText(daftar.size() + " data");
    }

    /**
     * Ambil isi form + validasi. Mengembalikan null kalau tidak valid.
     */
    private Barang bacaForm() {
        String kode = tfKode.getText().trim();
        String nama = tfNama.getText().trim();
        if (kode.isEmpty() || nama.isEmpty()) {
            peringatan("Kode dan nama tidak boleh kosong.");
            return null;
        }
        try {
            int stok = Integer.parseInt(tfStok.getText().trim());
            int harga = Integer.parseInt(tfHarga.getText().trim());
            if (stok < 0 || harga < 0) {
                peringatan("Stok dan harga tidak boleh negatif.");
                return null;
            }
            return new Barang(kode, nama, stok, harga);
        } catch (NumberFormatException e) {
            peringatan("Stok dan harga harus berupa angka bulat.");
            return null;
        }
    }

    private void bersihkan() {
        tfKode.setText("");
        tfNama.setText("");
        tfStok.setText("");
        tfHarga.setText("");
        tabel.clearSelection();
    }

    private void peringatan(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Peringatan",
                JOptionPane.WARNING_MESSAGE);
    }

    private void gagal(String aksi, Exception e) {
        String sebab;
        if (e instanceof IllegalStateException) {
            sebab = e.getMessage();
        } else {
            SQLException s = (SQLException) e;
            if (s.getErrorCode() == 1062) {
                sebab = "kode sudah dipakai.";
            } else if (s.getErrorCode() == 3819 || s.getErrorCode() == 4025) {
                sebab = "data melanggar batasan tabel.";
            } else {
                sebab = "koneksi atau query bermasalah (SQLState="
                        + s.getSQLState() + ").";
            }
        }
        JOptionPane.showMessageDialog(this, "Gagal " + aksi + ": " + sebab,
                "Error", JOptionPane.ERROR_MESSAGE);
    }
}

// gagal
