package t04;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/** Semua akses SQL ke tabel barang ada di sini. */
public class BarangDao {

    private static final String KOLOM = "SELECT kode, nama, stok, harga FROM barang ";

    /** Ambil semua barang. */
    public List<Barang> semua() throws SQLException {
        String sql = KOLOM + "ORDER BY kode";
        try (Connection c = Db.buka();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            return baca(rs);
        }
    }

    /** Cari barang berdasarkan sebagian kode atau nama. */
    public List<Barang> cari(String kataKunci) throws SQLException {
        String sql = KOLOM + "WHERE kode LIKE ? OR nama LIKE ? ORDER BY kode";
        try (Connection c = Db.buka();
             PreparedStatement ps = c.prepareStatement(sql)) {
            String pola = "%" + kataKunci + "%";
            ps.setString(1, pola);
            ps.setString(2, pola);
            try (ResultSet rs = ps.executeQuery()) {
                return baca(rs);
            }
        }
    }

    /** INSERT. Mengembalikan jumlah baris yang terpengaruh. */
    public int tambah(Barang b) throws SQLException {
        String sql = "INSERT INTO barang (kode, nama, stok, harga) VALUES (?, ?, ?, ?)";
        try (Connection c = Db.buka();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, b.kode);
            ps.setString(2, b.nama);
            ps.setInt(3, b.stok);
            ps.setInt(4, b.harga);
            return ps.executeUpdate();
        }
    }

    /** UPDATE berdasarkan kode. Mengembalikan jumlah baris yang terpengaruh. */
    public int ubah(Barang b) throws SQLException {
        String sql = "UPDATE barang SET nama = ?, stok = ?, harga = ? WHERE kode = ?";
        try (Connection c = Db.buka();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, b.nama);
            ps.setInt(2, b.stok);
            ps.setInt(3, b.harga);
            ps.setString(4, b.kode);
            return ps.executeUpdate();
        }
    }

    /** DELETE berdasarkan kode. Mengembalikan jumlah baris yang terpengaruh. */
    public int hapus(String kode) throws SQLException {
        String sql = "DELETE FROM barang WHERE kode = ?";
        try (Connection c = Db.buka();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, kode);
            return ps.executeUpdate();
        }
    }

    // ResultSet diubah jadi List sebelum ditutup
    private List<Barang> baca(ResultSet rs) throws SQLException {
        List<Barang> hasil = new ArrayList<>();
        while (rs.next()) {
            hasil.add(new Barang(rs.getString("kode"), rs.getString("nama"),
                    rs.getInt("stok"), rs.getInt("harga")));
        }
        return hasil;
    }
}
