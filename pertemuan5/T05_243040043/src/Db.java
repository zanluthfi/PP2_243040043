
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class Db {
    private Db() { }

    private static String env(String nama) {
        String nilai = System.getenv(nama);
        if (nilai == null || nilai.trim().isEmpty()) {
            throw new IllegalStateException("Konfigurasi belum tersedia: " + nama);
        }
        return nilai;
    }

    public static Connection buka() throws SQLException {
        return DriverManager.getConnection(
                env("PP2_DB_URL"), env("PP2_DB_USER"), env("PP2_DB_PASSWORD"));
    }
}