
import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            BarangDAO dao = new JdbcBarangDAO();
            new FormBarang(dao).setVisible(true);
        });
    }
}
