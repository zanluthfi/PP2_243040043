
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class BarangTabelModel extends AbstractTableModel {

    private final String[] kolom = {"Kode", "Nama", "Kategori", "Jumlah", "Harga", "Nilai Stok"};

    private final List<Barang> data = new ArrayList<>();

    public Barang getBarang(int index) {
        return data.get(index);
    }

    public boolean kodeSudahAda(String kode) {
        for (Barang barang : data) {
            if (barang.getKode().equalsIgnoreCase(kode)) {
                return true;
            }
        }
        return false;
    }

    public void tambahBarang(Barang barang) {
        data.add(barang);
        fireTableRowsInserted(data.size() - 1, data.size() - 1);
    }

    public void ubahBarang(int baris, Barang barang) {
        data.set(baris, barang);
        fireTableRowsUpdated(baris, baris);
    }

    public void hapusBarang(int baris) {
        data.remove(baris);
        fireTableRowsDeleted(baris, baris);
    }

    @Override
    public int getRowCount() {
        return data.size();
    }

    @Override
    public int getColumnCount() {
        return kolom.length;
    }

    @Override
    public String getColumnName(int kolom) {
        return this.kolom[kolom];
    }

    @Override
    public boolean isCellEditable(int baris, int kolom) {
        return false;
    }

    @Override
    public Class<?> getColumnClass(int kolom) {
        return switch (kolom) {
            case 3 ->
                Integer.class;
            case 4, 5 ->
                Double.class;
            default ->
                String.class;
        };
    }

    @Override
    public Object getValueAt(int baris, int kolom) {
        Barang barang = data.get(baris);
        return switch (kolom) {
            case 0 ->
                barang.getKode();
            case 1 ->
                barang.getNama();
            case 2 ->
                barang.getKategori();
            case 3 ->
                barang.getJumlah();
            case 4 ->
                barang.getHarga();
            case 5 ->
                barang.getNilaiStok();
            default ->
                null;
        };
    }
}
