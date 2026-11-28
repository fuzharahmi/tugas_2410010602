import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.DefaultTableModel;

public class Dbcrud {

    public static final String OK = "OK";
    public static final String DUPLIKAT = "DUPLIKAT";           // error MySQL 1062
    public static final String FK_DIPAKAI = "FK_DIPAKAI";       // error MySQL 1451
    public static final String FK_TIDAK_ADA = "FK_TIDAK_ADA";   // error MySQL 1452
    
    public DefaultTableModel tampil(String tabel, String idKolom) throws SQLException {
        try (Statement st = ConfigDB.getKoneksi().createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM " + tabel + " ORDER BY " + idKolom)) {
            ResultSetMetaData md = rs.getMetaData();
            int n = md.getColumnCount();
            String[] kolom = new String[n];
            for (int i = 0; i < n; i++) kolom[i] = md.getColumnLabel(i + 1);
            DefaultTableModel model = new DefaultTableModel(kolom, 0) {
                @Override public boolean isCellEditable(int r, int c) { return false; }
            };
            while (rs.next()) {
                Object[] baris = new Object[n];
                for (int i = 0; i < n; i++) baris[i] = rs.getObject(i + 1);
                model.addRow(baris);
            }
            return model;
        }
    }

    public List<Object[]> pilihanFk(String tabel, String idKolom, String labelKolom) throws SQLException {
        List<Object[]> hasil = new ArrayList<>();
        try (Statement st = ConfigDB.getKoneksi().createStatement();
             ResultSet rs = st.executeQuery("SELECT " + idKolom + ", " + labelKolom
                     + " FROM " + tabel + " ORDER BY " + idKolom)) {
            while (rs.next()) hasil.add(new Object[]{rs.getInt(1), rs.getString(2)});
        }
        return hasil;
    }

    public boolean idSudahAda(String tabel, String idKolom, int id) throws SQLException {
        try (PreparedStatement ps = ConfigDB.getKoneksi()
                .prepareStatement("SELECT COUNT(*) FROM " + tabel + " WHERE " + idKolom + " = ?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getInt(1) > 0;
            }
        }
    }

    /** CREATE. */
    public String simpan(String tabel, String idKolom, Integer id,
                         List<String> kolom, List<Object> nilai) throws SQLException {
        List<String> k = new ArrayList<>(kolom);
        List<Object> v = new ArrayList<>(nilai);
        if (id != null) {
            if (idSudahAda(tabel, idKolom, id)) return DUPLIKAT;
            k.add(0, idKolom);
            v.add(0, id);
        }
        StringBuilder tanya = new StringBuilder();
        for (int i = 0; i < k.size(); i++) tanya.append(i == 0 ? "?" : ",?");
        String sql = "INSERT INTO " + tabel + " (" + String.join(",", k) + ") VALUES (" + tanya + ")";
        return eksekusi(sql, v);
    }

    /** UPDATE */
    public String ubah(String tabel, String idKolom, int id,
                       List<String> kolom, List<Object> nilai) throws SQLException {
        StringBuilder set = new StringBuilder();
        for (int i = 0; i < kolom.size(); i++) set.append(i == 0 ? "" : ", ").append(kolom.get(i)).append("=?");
        List<Object> v = new ArrayList<>(nilai);
        v.add(id);
        return eksekusi("UPDATE " + tabel + " SET " + set + " WHERE " + idKolom + "=?", v);
    }

    /** DELETE */
    public String hapus(String tabel, String idKolom, int id) throws SQLException {
        List<Object> v = new ArrayList<>();
        v.add(id);
        return eksekusi("DELETE FROM " + tabel + " WHERE " + idKolom + "=?", v);
    }

    private String eksekusi(String sql, List<Object> param) throws SQLException {
        try (PreparedStatement ps = ConfigDB.getKoneksi().prepareStatement(sql)) {
            for (int i = 0; i < param.size(); i++) {
                Object o = param.get(i);
                if (o == null) ps.setNull(i + 1, Types.VARCHAR);
                else ps.setObject(i + 1, o);
            }
            ps.executeUpdate();
            return OK;
        } catch (SQLException e) {
            switch (e.getErrorCode()) {
                case 1062: return DUPLIKAT;
                case 1451: return FK_DIPAKAI;
                case 1452: return FK_TIDAK_ADA;
                default: throw e;
            }
        }
    }
}