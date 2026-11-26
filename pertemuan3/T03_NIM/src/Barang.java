
public class Barang {

    private final String kode;
    private final String nama;
    private final String kategori;
    private final int jumlah;
    private final double harga;

    public Barang(String kode, String nama, String kategori, int jumlah, double harga) {
        this.kode = kode;
        this.nama = nama;
        this.kategori = kategori;
        this.jumlah = jumlah;
        this.harga = harga;
    }

    public String getKode() {
        return kode;
    }

    public String getNama() {
        return nama;
    }

    public String getKategori() {
        return kategori;
    }

    public int getJumlah() {
        return jumlah;
    }

    public double getHarga() {
        return harga;
    }

    public double getNilaiStok() {
        return jumlah * harga;
    }
}
