package t04;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class Db {

    private Db() {
    }

    public static Connection buka() throws SQLException {
        Properties p = new Properties();
        try (InputStream in = Db.class.getResourceAsStream("db.properties")) {
            if (in == null) {
                throw new IllegalStateException(
                        "File db.properties tidak ditemukan di src/main/resources.");
            }
            p.load(in);
        } catch (IOException e) {
            throw new IllegalStateException("File db.properties tidak bisa dibaca.");
        }
        return DriverManager.getConnection(
                p.getProperty("url"), p.getProperty("user"), p.getProperty("password"));
    }
}
