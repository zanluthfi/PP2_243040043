
import java.sql.SQLException;
import java.util.List;

public interface BarangDAO {

    // gagal (termasuk kode ganda) -> SQLException
    void simpan(Barang barang) throws SQLException;

    // hasil: jumlah baris terpengaruh, 0 = tidak ada perubahan
    int ubah(Barang barang) throws SQLException;

    int hapus(String kode) throws SQLException;

    // hasil: null jika tidak ditemukan
    Barang cari(String kode) throws SQLException;

    // hasil: list kosong jika belum ada data
    List<Barang> semua() throws SQLException;
}
