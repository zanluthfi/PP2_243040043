package t04;

/** Data satu barang (satu baris tabel barang). */
public class Barang {
    public final String kode;
    public final String nama;
    public final int stok;
    public final int harga;

    public Barang(String kode, String nama, int stok, int harga) {
        this.kode = kode;
        this.nama = nama;
        this.stok = stok;
        this.harga = harga;
    }
}
