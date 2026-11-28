import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConfigDB {
    private static final String URL  = "jdbc:mysql://localhost:3306/pariwisata_2410010602?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASS = "";

    private static Connection koneksi;

    public static Connection getKoneksi() throws SQLException {
        if (koneksi == null || koneksi.isClosed()) {
            koneksi = DriverManager.getConnection(URL, USER, PASS);
        }
        return koneksi;
    }

    public static void main(String[] args) {
        try {
            getKoneksi();
            System.out.println("Koneksi berhasil");
        } catch (SQLException e) {
            System.err.println("Koneksi gagal: " + e.getMessage());
        }
    }
}