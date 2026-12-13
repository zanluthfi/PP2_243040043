
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JdbcBarangDAO implements BarangDAO {

    @Override
    public void simpan(Barang b) throws SQLException {
        String sql = "INSERT INTO barang (kode, nama, stok) VALUES (?, ?, ?)";
        try (Connection c = Db.buka(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, b.getKode());
            p.setString(2, b.getNama());
            p.setInt(3, b.getStok());
            if (p.executeUpdate() != 1) {
                throw new SQLException("Penambahan bukan satu baris.");
            }
        }
    }

    @Override
    public int ubah(Barang b) throws SQLException {
        String sql = "UPDATE barang SET nama = ?, stok = ? WHERE kode = ?";
        try (Connection c = Db.buka(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, b.getNama());
            p.setInt(2, b.getStok());
            p.setString(3, b.getKode());
            return p.executeUpdate();
        }
    }

    @Override
    public int hapus(String kode) throws SQLException {
        String sql = "DELETE FROM barang WHERE kode = ?";
        try (Connection c = Db.buka(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, kode);
            return p.executeUpdate();
        }
    }

    @Override
    public Barang cari(String kode) throws SQLException {
        String sql = "SELECT kode, nama, stok FROM barang WHERE kode = ?";
        try (Connection c = Db.buka(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, kode);
            try (ResultSet r = p.executeQuery()) {
                return r.next() ? petakan(r) : null;
            }
        }
    }

    @Override
    public List<Barang> semua() throws SQLException {
        List<Barang> hasil = new ArrayList<>();
        String sql = "SELECT kode, nama, stok FROM barang ORDER BY kode";
        try (Connection c = Db.buka(); PreparedStatement p = c.prepareStatement(sql); ResultSet r = p.executeQuery()) {
            while (r.next()) {
                hasil.add(petakan(r));
            }
        }
        return hasil;
    }

    private Barang petakan(ResultSet r) throws SQLException {
        return new Barang(r.getString("kode"), r.getString("nama"), r.getInt("stok"));
    }
}
