# tugas\_2410010602

Tugas UTS Pemrograman Berbasis Objek 2: aplikasi Java (NetBeans) yang terhubung ke database MySQL.

* **Nama:** Mahfuzhatur Rahmi
* **NPM:** 2410010602
* **Topik:** Pariwisata (Objek Wisata Jakarta Pusat)
* **Jurnal referensi:** Apandi, A. (2023). Pembuatan Website Sistem Informasi Objek Wisata Menggunakan Pendekatan OOAD. Jurnal Teknik dan Science, 2(2), 23-33. https://doi.org/10.56127/jts.v2i2.633

## Isi project

|**File**|**Fungsi**|
|-|-|
|`ConfigDB.java`|Koneksi ke database|
|`dbcrud.java`|Proses CRUD (Statement, ResultSet, PreparedStatement)|
|`FrameCrud.java`|Form CRUD yang dipakai semua tabel|
|`Main.java`|Menu utama (Kategori, Objek Wisata, Galeri, User, Pesan)|
|`pariwisata\_2410010602.sql`|Database dan data awal|

## Cara menjalankan

1. Nyalakan **Apache** dan **MySQL** di XAMPP.
2. Buka `localhost/phpmyadmin`, lalu **Import** file `pariwisata\_2410010602.sql`.
3. Buka project di NetBeans dan tambahkan library **MySQL JDBC Driver**.
4. Jalankan `Main.java`.

Koneksi default: `localhost:3306`, user `root`, password kosong (ubah di `ConfigDB.java` bila berbeda).

