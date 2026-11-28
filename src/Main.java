import java.awt.*;
import javax.swing.*;

public class Main extends JFrame {

    public Main() {
        setTitle("Sistem Informasi Objek Wisata - tugas_2410010602");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(7, 1, 8, 8));
        ((JComponent) getContentPane()).setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        JLabel judul = new JLabel("MENU UTAMA", SwingConstants.CENTER);
        judul.setFont(judul.getFont().deriveFont(Font.BOLD, 18f));
        add(judul);

        tombol("Data Kategori", () -> new FrameCrud("Data Kategori", "tbl_kategori", "Id_k",
            FrameCrud.Field.teks("Nama", "Nama", true)));

        tombol("Data Objek Wisata", () -> new FrameCrud("Data Objek Wisata", "tbl_objekwis", "Id_obj",
            FrameCrud.Field.fk("Kategori", "Id_k", "tbl_kategori", "Id_k", "Nama"),
            FrameCrud.Field.teks("Nama", "Nama", true),
            FrameCrud.Field.area("Alamat", "Alamat", false),
            FrameCrud.Field.teks("Telp", "Telp", false),
            FrameCrud.Field.teks("Fax", "Fax", false),
            FrameCrud.Field.teks("Email", "Email", false),
            FrameCrud.Field.teks("Website", "Website", false),
            FrameCrud.Field.teks("Jadwal", "Jadwal", false),
            FrameCrud.Field.teks("Tiket", "Tiket", false),
            FrameCrud.Field.area("Produk Unggul", "Produkunggul", false),
            FrameCrud.Field.area("Deskripsi", "Deskripsi", false),
            FrameCrud.Field.teks("Peta (maks 30 huruf)", "Peta", false),
            FrameCrud.Field.teks("Foto (nama file)", "Foto", false)));

        tombol("Data Galeri", () -> new FrameCrud("Data Galeri", "tbl_galeri", "Id_foto",
            FrameCrud.Field.teks("Judul", "Judul", true),
            FrameCrud.Field.teks("Nama File", "Nama_file", true),
            FrameCrud.Field.fk("Objek Wisata", "Id_objek", "tbl_objekwis", "Id_obj", "Nama")));

        tombol("Data User", () -> new FrameCrud("Data User", "tbl_user", "Id_user",
            FrameCrud.Field.teks("Username", "Username", true),
            FrameCrud.Field.teks("Password", "Password", true),
            FrameCrud.Field.teks("Nama", "Nama", true),
            FrameCrud.Field.teks("Email", "Email", false),
            FrameCrud.Field.teks("Ket (angka)", "Ket", false),
            FrameCrud.Field.pilihan("Level", "Level", "admin", "tamu"),
            FrameCrud.Field.pilihan("Aktif", "Aktif", "1", "0")));

        tombol("Data Pesan", () -> new FrameCrud("Data Pesan", "tbl_pesan", "Id_pesan",
            FrameCrud.Field.fk("Pengirim", "Id_pengirim", "tbl_user", "Id_user", "Nama"),
            FrameCrud.Field.area("Isi Pesan", "Isi_pesan", true),
            FrameCrud.Field.pilihan("Baca (0=belum, 1=sudah)", "Baca", "0", "1"),
            FrameCrud.Field.fk("Penerima", "Id_penerima", "tbl_user", "Id_user", "Nama")));

        setSize(380, 400);
        setLocationRelativeTo(null);
    }

    private void tombol(String teks, java.util.function.Supplier<JFrame> frame) {
        JButton b = new JButton(teks);
        b.addActionListener(e -> frame.get().setVisible(true));
        add(b);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}