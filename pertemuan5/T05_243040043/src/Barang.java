
public final class Barang {

    private final String kode;
    private final String nama;
    private final int stok;

    public Barang(String kode, String nama, int stok) {
        if (kode == null || kode.trim().isEmpty()) {
            throw new IllegalArgumentException("Kode wajib diisi.");
        }
        if (nama == null || nama.trim().isEmpty() || nama.trim().length() > 100) {
            throw new IllegalArgumentException("Nama wajib diisi, maksimal 100 karakter.");
        }
        if (stok < 0) {
            throw new IllegalArgumentException("Stok tidak boleh negatif.");
        }
        this.kode = kode.trim();
        this.nama = nama.trim();
        this.stok = stok;
    }

    public String getKode() {
        return kode;
    }

    public String getNama() {
        return nama;
    }

    public int getStok() {
        return stok;
    }
}
