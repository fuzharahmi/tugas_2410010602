import java.awt.*;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class FrameCrud extends JFrame {

    // ---------- definisi field ----------
    public static class Field {
        static final int TEKS = 0, AREA = 1, FK = 2, PILIHAN = 3;
        final String label, kolom; final int tipe; final boolean wajib;
        String fkTabel, fkId, fkLabel; String[] pilihan;
        JComponent komponen;

        private Field(String label, String kolom, int tipe, boolean wajib) {
            this.label = label; this.kolom = kolom; this.tipe = tipe; this.wajib = wajib;
        }
        public static Field teks(String label, String kolom, boolean wajib) { return new Field(label, kolom, TEKS, wajib); }
        public static Field area(String label, String kolom, boolean wajib) { return new Field(label, kolom, AREA, wajib); }
        public static Field fk(String label, String kolom, String fkTabel, String fkId, String fkLabel) {
            Field f = new Field(label, kolom, FK, true);
            f.fkTabel = fkTabel; f.fkId = fkId; f.fkLabel = fkLabel; return f;
        }
        public static Field pilihan(String label, String kolom, String... p) {
            Field f = new Field(label, kolom, PILIHAN, true); f.pilihan = p; return f;
        }
    }

    private static class Item {
        final int id; final String label;
        Item(int id, String label) { this.id = id; this.label = label; }
        @Override public String toString() { return id + " - " + label; }
    }

    // ---------- atribut ----------
    private final Dbcrud db = new Dbcrud();
    private final String tabelDb, idKolom;
    private final Field[] fields;
    private final JTextField txtId = new JTextField();
    private DefaultTableModel model;
    private final JTable tabel = new JTable();

    public FrameCrud(String judul, String tabelDb, String idKolom, Field... fields) {
        this.tabelDb = tabelDb; this.idKolom = idKolom; this.fields = fields;
        setTitle(judul);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        ((JComponent) getContentPane()).setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // ----- form -----
        JPanel form = new JPanel(new GridBagLayout());
        txtId.setToolTipText("Kosongkan agar ID dibuat otomatis (AUTO_INCREMENT)");
        tambahBaris(form, 0, idKolom + " (kosong = otomatis)", txtId);
        int r = 1;
        for (Field f : fields) {
            JComponent tampil;
            switch (f.tipe) {
                case Field.AREA:
                    JTextArea ta = new JTextArea(3, 18);
                    ta.setLineWrap(true);
                    f.komponen = ta;
                    tampil = new JScrollPane(ta);
                    break;
                case Field.FK:
                    JComboBox<Item> cbFk = new JComboBox<>();
                    muatFk(cbFk, f);
                    f.komponen = cbFk; tampil = cbFk;
                    break;
                case Field.PILIHAN:
                    JComboBox<String> cb = new JComboBox<>(f.pilihan);
                    f.komponen = cb; tampil = cb;
                    break;
                default:
                    JTextField tf = new JTextField(18);
                    f.komponen = tf; tampil = tf;
            }
            tambahBaris(form, r++, f.label + (f.wajib && f.tipe <= 1 ? " *" : ""), tampil);
        }

        JButton btnSimpan = new JButton("Simpan");
        JButton btnUbah = new JButton("Ubah");
        JButton btnHapus = new JButton("Hapus");
        JButton btnBersih = new JButton("Bersihkan");
        JPanel tombol = new JPanel(new FlowLayout(FlowLayout.LEFT));
        tombol.add(btnSimpan); tombol.add(btnUbah); tombol.add(btnHapus); tombol.add(btnBersih);

        JPanel kiri = new JPanel(new BorderLayout());
        kiri.add(new JScrollPane(form), BorderLayout.CENTER);
        kiri.add(tombol, BorderLayout.SOUTH);

        tabel.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, kiri, new JScrollPane(tabel));
        split.setResizeWeight(0.3);
        add(split, BorderLayout.CENTER);

        // ----- event -----
        btnSimpan.addActionListener(e -> simpan());
        btnUbah.addActionListener(e -> ubah());
        btnHapus.addActionListener(e -> hapus());
        btnBersih.addActionListener(e -> bersih());
        tabel.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tabel.getSelectedRow() >= 0) tampilkanTerpilih();
        });

        muatTabel();
        setSize(1150, 600);
        setLocationRelativeTo(null);
    }

    private void tambahBaris(JPanel p, int row, String label, JComponent c) {
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(3, 3, 3, 3);
        g.gridy = row; g.anchor = GridBagConstraints.NORTHWEST;
        g.gridx = 0; p.add(new JLabel(label), g);
        g.gridx = 1; g.weightx = 1; g.fill = GridBagConstraints.HORIZONTAL; p.add(c, g);
    }

    // ---------- READ ----------
    private void muatFk(JComboBox<Item> cb, Field f) {
        try {
            for (Object[] o : db.pilihanFk(f.fkTabel, f.fkId, f.fkLabel)) cb.addItem(new Item((Integer) o[0], (String) o[1]));
        } catch (SQLException ex) { error(ex); }
    }

    private void muatTabel() {
        try {
            model = db.tampil(tabelDb, idKolom);
            tabel.setModel(model);
        } catch (SQLException ex) { error(ex); }
    }

    private void tampilkanTerpilih() {
        int r = tabel.getSelectedRow();
        txtId.setText(nilaiTabel(r, idKolom));
        for (Field f : fields) {
            String v = nilaiTabel(r, f.kolom);
            switch (f.tipe) {
                case Field.FK:
                    JComboBox<?> cb = (JComboBox<?>) f.komponen;
                    for (int i = 0; i < cb.getItemCount(); i++)
                        if (String.valueOf(((Item) cb.getItemAt(i)).id).equals(v)) { cb.setSelectedIndex(i); break; }
                    break;
                case Field.PILIHAN:
                    ((JComboBox<?>) f.komponen).setSelectedItem(v);
                    break;
                case Field.AREA:
                    ((JTextArea) f.komponen).setText(v); break;
                default:
                    ((JTextField) f.komponen).setText(v);
            }
        }
    }

    private String nilaiTabel(int row, String kolom) {
        Object v = model.getValueAt(row, model.findColumn(kolom));
        return v == null ? "" : v.toString();
    }

    // ---------- ambil nilai form ----------
    private Object nilai(Field f) {
        switch (f.tipe) {
            case Field.FK: {
                Object o = ((JComboBox<?>) f.komponen).getSelectedItem();
                return o == null ? null : ((Item) o).id;
            }
            case Field.PILIHAN: return ((JComboBox<?>) f.komponen).getSelectedItem();
            case Field.AREA: return kosongNull(((JTextArea) f.komponen).getText());
            default: return kosongNull(((JTextField) f.komponen).getText());
        }
    }

    private String kosongNull(String s) { s = s.trim(); return s.isEmpty() ? null : s; }

    private boolean valid() {
        for (Field f : fields) {
            if (nilai(f) == null && f.wajib) { warn(f.label + " wajib diisi!"); return false; }
        }
        return true;
    }

    private List<String> daftarKolom() {
        List<String> k = new ArrayList<>();
        for (Field f : fields) k.add(f.kolom);
        return k;
    }

    private List<Object> daftarNilai() {
        List<Object> v = new ArrayList<>();
        for (Field f : fields) v.add(nilai(f));
        return v;
    }

    // ---------- CREATE ----------
    private void simpan() {
        if (!valid()) return;
        Integer id = null;
        if (!txtId.getText().trim().isEmpty()) {
            try { id = Integer.parseInt(txtId.getText().trim()); }
            catch (NumberFormatException ex) { warn("ID harus berupa angka!"); return; }
        }
        try {
            String hasil = db.simpan(tabelDb, idKolom, id, daftarKolom(), daftarNilai());
            if (!laporkan(hasil, "Data berhasil disimpan", id)) return;
            bersih(); muatTabel();
        } catch (SQLException ex) { error(ex); }
    }

    // ---------- UPDATE ----------
    private void ubah() {
        if (txtId.getText().isEmpty()) { warn("Pilih data di tabel dulu!"); return; }
        if (!valid()) return;
        try {
            String hasil = db.ubah(tabelDb, idKolom, Integer.parseInt(txtId.getText().trim()), daftarKolom(), daftarNilai());
            if (!laporkan(hasil, "Data berhasil diubah", null)) return;
            bersih(); muatTabel();
        } catch (SQLException ex) { error(ex); }
    }

    // ---------- DELETE ----------
    private void hapus() {
        if (txtId.getText().isEmpty()) { warn("Pilih data di tabel dulu!"); return; }
        if (JOptionPane.showConfirmDialog(this, "Yakin hapus data dengan ID " + txtId.getText() + "?",
                "Konfirmasi", JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) return;
        try {
            String hasil = db.hapus(tabelDb, idKolom, Integer.parseInt(txtId.getText().trim()));
            if (!laporkan(hasil, "Data berhasil dihapus", null)) return;
            bersih(); muatTabel();
        } catch (SQLException ex) { error(ex); }
    }

    private boolean laporkan(String status, String pesanOk, Integer id) {
        switch (status) {
            case Dbcrud.OK: info(pesanOk); return true;
            case Dbcrud.DUPLIKAT: warn("Duplicate key: data dengan ID" + (id == null ? "" : " " + id) + " sudah ada."); return false;
            case Dbcrud.FK_DIPAKAI: warn("Data ini masih dipakai oleh tabel lain, tidak bisa dihapus."); return false;
            case Dbcrud.FK_TIDAK_ADA: warn("Data referensi (foreign key) tidak ditemukan."); return false;
            default: warn(status); return false;
        }
    }

    private void bersih() {
        txtId.setText("");
        for (Field f : fields) {
            if (f.tipe == Field.TEKS) ((JTextField) f.komponen).setText("");
            else if (f.tipe == Field.AREA) ((JTextArea) f.komponen).setText("");
            else ((JComboBox<?>) f.komponen).setSelectedIndex(0);
        }
        tabel.clearSelection();
    }

    private void info(String m) { JOptionPane.showMessageDialog(this, m, "Info", JOptionPane.INFORMATION_MESSAGE); }
    private void warn(String m) { JOptionPane.showMessageDialog(this, m, "Peringatan", JOptionPane.WARNING_MESSAGE); }
    private void error(Exception ex) { JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE); }
}