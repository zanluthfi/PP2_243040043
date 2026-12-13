
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class MemoriBarangDAO implements BarangDAO {

    // tidak membedakan huruf besar/kecil, seperti collation umum MySQL
    private final Map<String, Barang> data = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);

    @Override
    public void simpan(Barang b) throws SQLException {
        if (data.containsKey(b.getKode())) {
            throw new SQLException("Kode sudah dipakai.");
        }
        data.put(b.getKode(), b);
    }

    @Override
    public int ubah(Barang b) {
        Barang lama = data.get(b.getKode());
        if (lama == null) {
            return 0;
        }
        data.put(b.getKode(), new Barang(lama.getKode(), b.getNama(), b.getStok()));
        return 1;
    }

    @Override
    public int hapus(String kode) {
        return data.remove(kode) == null ? 0 : 1;
    }

    @Override
    public Barang cari(String kode) {
        return data.get(kode);
    }

    @Override
    public List<Barang> semua() {
        return new ArrayList<>(data.values());
    }
}
