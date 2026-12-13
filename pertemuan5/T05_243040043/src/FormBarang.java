
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.sql.SQLException;
import java.util.List;
import java.util.concurrent.ExecutionException;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class FormBarang extends JFrame {

    private final BarangDAO dao;

    private final JTextField txtKode = new JTextField();
    private final JTextField txtNama = new JTextField();
    private final JTextField txtStok = new JTextField();
    private final DefaultTableModel model
            = new DefaultTableModel(new String[]{"Kode", "Nama", "Stok"}, 0) {
        @Override
        public boolean isCellEditable(int baris, int kolom) {
            return false;
        }
    };
    private final JTable tabel = new JTable(model);

    public FormBarang(BarangDAO dao) {
        super("Data Barang");
        this.dao = dao;

        JPanel input = new JPanel(new GridLayout(3, 2, 5, 5));
        input.add(new JLabel("Kode"));
        input.add(txtKode);
        input.add(new JLabel("Nama"));
        input.add(txtNama);
        input.add(new JLabel("Stok"));
        input.add(txtStok);

        JPanel tombol = new JPanel();
        tambahTombol(tombol, "Simpan", this::simpan);
        tambahTombol(tombol, "Ubah", this::ubah);
        tambahTombol(tombol, "Hapus", this::hapus);
        tambahTombol(tombol, "Cari", this::cari);
        tambahTombol(tombol, "Muat Ulang", this::muatData);

        add(input, BorderLayout.NORTH);
        add(new JScrollPane(tabel), BorderLayout.CENTER);
        add(tombol, BorderLayout.SOUTH);

        tabel.getSelectionModel().addListSelectionListener(e -> pilihBaris());

        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        muatData();
    }

    private void tambahTombol(JPanel panel, String teks, Runnable aksi) {
        JButton b = new JButton(teks);
        b.addActionListener(e -> aksi.run());
        panel.add(b);
    }

    private void pilihBaris() {
        int barisView = tabel.getSelectedRow();
        if (barisView < 0) {
            return;
        }
        int barisModel = tabel.convertRowIndexToModel(barisView);
        txtKode.setText(model.getValueAt(barisModel, 0).toString());
        txtNama.setText(model.getValueAt(barisModel, 1).toString());
        txtStok.setText(model.getValueAt(barisModel, 2).toString());
    }

    private Barang bacaForm() {
        int stok;
        try {
            stok = Integer.parseInt(txtStok.getText().trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Stok harus bilangan bulat.");
        }
        return new Barang(txtKode.getText(), txtNama.getText(), stok);
    }

    private void simpan() {
        try {
            Barang b = bacaForm();
            proses(() -> {
                if (dao.cari(b.getKode()) != null) {
                    return "Kode sudah dipakai, data tidak disimpan.";
                }
                dao.simpan(b);
                return "Data berhasil disimpan.";
            });
        } catch (IllegalArgumentException e) {
            pesan(e.getMessage());
        }
    }

    private void ubah() {
        try {
            Barang b = bacaForm();
            proses(() -> dao.ubah(b) == 1
                    ? "Data berhasil diubah."
                    : "Tidak ada perubahan. Silakan muat ulang.");
        } catch (IllegalArgumentException e) {
            pesan(e.getMessage());
        }
    }

    private void hapus() {
        String kode = txtKode.getText().trim();
        if (kode.isEmpty()) {
            pesan("Kode wajib diisi.");
            return;
        }
        proses(() -> dao.hapus(kode) == 1
                ? "Data berhasil dihapus."
                : "Tidak ada data yang dihapus.");
    }

    private void cari() {
        String kode = txtKode.getText().trim();
        if (kode.isEmpty()) {
            pesan("Kode wajib diisi.");
            return;
        }
        proses(() -> {
            Barang b = dao.cari(kode);
            return b == null
                    ? "Data tidak ditemukan."
                    : "Ditemukan: " + b.getKode() + " - " + b.getNama() + ", stok " + b.getStok();
        });
    }

    private interface Aksi {

        String jalankan() throws SQLException;
    }

    private void proses(Aksi aksi) {
        new SwingWorker<String, Void>() {
            @Override
            protected String doInBackground() throws Exception {
                return aksi.jalankan();
            }

            @Override
            protected void done() {
                try {
                    pesan(get());
                    muatData();
                } catch (InterruptedException | ExecutionException e) {
                    pesan("Operasi gagal. Periksa koneksi/konfigurasi database.");
                }
            }
        }.execute();
    }

    private void muatData() {
        new SwingWorker<List<Barang>, Void>() {
            @Override
            protected List<Barang> doInBackground() throws Exception {
                return dao.semua();
            }

            @Override
            protected void done() {
                try {
                    List<Barang> daftar = get();
                    model.setRowCount(0);
                    for (Barang b : daftar) {
                        model.addRow(new Object[]{b.getKode(), b.getNama(), b.getStok()});
                    }
                } catch (InterruptedException | ExecutionException e) {
                    pesan("Daftar gagal dimuat. Periksa koneksi/konfigurasi database.");
                }
            }
        }.execute();
    }

    private void pesan(String teks) {
        JOptionPane.showMessageDialog(this, teks);
    }
}
