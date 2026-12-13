
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class main {

    public static void main(String[] args) {
        String sql = "SELECT * FROM barang";

        try (Connection c = database.buka(); PreparedStatement ps = c.prepareStatement(sql)) {
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    System.out.println(rs.getString("nama") + " " + rs.getInt("stok"));
                }
            }
        } catch (SQLException e) {
            System.err.println("Ahhh olmos olmos olmos: " + e.getMessage());
        } catch (IllegalStateException e) {
            System.err.println(e.getMessage());
        }
    }
}
