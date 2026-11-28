-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Oct 09, 2026 at 10:18 PM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `pariwisata_2410010602`
--

-- --------------------------------------------------------

--
-- Table structure for table `tbl_galeri`
--

CREATE TABLE `tbl_galeri` (
  `Id_foto` int(11) NOT NULL,
  `Judul` varchar(100) NOT NULL,
  `Nama_file` varchar(100) NOT NULL,
  `Id_objek` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `tbl_galeri`
--

INSERT INTO `tbl_galeri` (`Id_foto`, `Judul`, `Nama_file`, `Id_objek`) VALUES
(1, 'Museum Nasional', 'museum_nasional.jpg', 1),
(2, 'Museum Taman Prasasti', 'taman_prasasti.jpg', 2),
(3, 'Plaza Indonesia', 'plaza_indonesia.jpg', 3),
(4, 'Grand Indonesia', 'grand_indonesia.jpg', 4);

-- --------------------------------------------------------

--
-- Table structure for table `tbl_kategori`
--

CREATE TABLE `tbl_kategori` (
  `Id_k` int(11) NOT NULL,
  `Nama` varchar(70) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `tbl_kategori`
--

INSERT INTO `tbl_kategori` (`Id_k`, `Nama`) VALUES
(1, 'Wisata Sejarah'),
(2, 'Wisata Belanja'),
(3, 'Wisata Kuliner'),
(4, 'Wisata Akomodasi');

-- --------------------------------------------------------

--
-- Table structure for table `tbl_objekwis`
--

CREATE TABLE `tbl_objekwis` (
  `Id_obj` int(11) NOT NULL,
  `Id_k` int(11) NOT NULL,
  `Nama` varchar(100) NOT NULL,
  `Alamat` varchar(500) DEFAULT NULL,
  `Telp` varchar(50) DEFAULT NULL,
  `Fax` varchar(50) DEFAULT NULL,
  `Email` varchar(100) DEFAULT NULL,
  `Website` varchar(100) DEFAULT NULL,
  `Jadwal` varchar(100) DEFAULT NULL,
  `Tiket` varchar(50) DEFAULT NULL,
  `Produkunggul` text DEFAULT NULL,
  `Deskripsi` text DEFAULT NULL,
  `Peta` varchar(30) DEFAULT NULL,
  `Foto` text DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `tbl_objekwis`
--

INSERT INTO `tbl_objekwis` (`Id_obj`, `Id_k`, `Nama`, `Alamat`, `Telp`, `Fax`, `Email`, `Website`, `Jadwal`, `Tiket`, `Produkunggul`, `Deskripsi`, `Peta`, `Foto`) VALUES
(1, 1, 'Museum Nasional', 'Jl. Medan Merdeka Barat No.12, Jakarta Pusat', '021-3868172', NULL, 'info@museumnasional.or.id', 'www.museumnasional.or.id', 'Selasa-Minggu 08.00-16.00', 'Rp 5.000', NULL, 'Museum arkeologi, sejarah, dan etnografi terbesar di Indonesia.', '-6.176,106.821', 'museum_nasional.jpg'),
(2, 1, 'Museum Taman Prasasti', 'Jl. Tanah Abang I No.1, Jakarta Pusat', '021-3853818', NULL, NULL, NULL, 'Selasa-Minggu 09.00-15.00', 'Rp 5.000', NULL, 'Bekas pemakaman Belanda yang kini jadi museum terbuka.', '-6.171,106.816', 'taman_prasasti.jpg'),
(3, 2, 'Plaza Indonesia', 'Jl. M.H. Thamrin Kav. 28-30, Jakarta Pusat', '021-29923333', NULL, NULL, 'www.plazaindonesia.com', 'Setiap hari 10.00-22.00', 'Gratis', NULL, 'Pusat perbelanjaan mewah di jantung Jakarta.', '-6.193,106.822', 'plaza_indonesia.jpg'),
(4, 4, 'Grand Indonesia', 'Jl. M.H. Thamrin No.1, Jakarta Pusat', '021-23581111', NULL, NULL, 'www.grand-indonesia.com', 'Setiap hari 10.00-22.00', 'Gratis', NULL, 'Kawasan mal, hotel, dan perkantoran terpadu.', '-6.195,106.820', 'grand_indonesia.jpg');

-- --------------------------------------------------------

--
-- Table structure for table `tbl_pesan`
--

CREATE TABLE `tbl_pesan` (
  `Id_pesan` int(11) NOT NULL,
  `Id_pengirim` int(11) NOT NULL,
  `Isi_pesan` text NOT NULL,
  `Baca` int(11) NOT NULL DEFAULT 0,
  `Id_penerima` int(11) NOT NULL,
  `Waktu_pesan` datetime NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `tbl_pesan`
--

INSERT INTO `tbl_pesan` (`Id_pesan`, `Id_pengirim`, `Isi_pesan`, `Baca`, `Id_penerima`, `Waktu_pesan`) VALUES
(1, 2, 'Halo admin, apakah Museum Nasional buka hari Senin?', 0, 1, '2026-10-10 03:57:00');

-- --------------------------------------------------------

--
-- Table structure for table `tbl_user`
--

CREATE TABLE `tbl_user` (
  `Id_user` int(11) NOT NULL,
  `Username` varchar(30) NOT NULL,
  `Password` varchar(30) NOT NULL,
  `Nama` varchar(30) NOT NULL,
  `Email` varchar(50) DEFAULT NULL,
  `Ket` int(11) DEFAULT NULL,
  `Level` varchar(10) NOT NULL,
  `Aktif` varchar(1) NOT NULL DEFAULT '1'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `tbl_user`
--

INSERT INTO `tbl_user` (`Id_user`, `Username`, `Password`, `Nama`, `Email`, `Ket`, `Level`, `Aktif`) VALUES
(1, 'admin', 'admin123', 'Administrator', 'admin@wisata.com', 1, 'admin', '1'),
(2, 'tamu1', 'tamu123', 'Budi Santoso', 'budi@gmail.com', 2, 'tamu', '1');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `tbl_galeri`
--
ALTER TABLE `tbl_galeri`
  ADD PRIMARY KEY (`Id_foto`),
  ADD KEY `fk_galeri_objek` (`Id_objek`);

--
-- Indexes for table `tbl_kategori`
--
ALTER TABLE `tbl_kategori`
  ADD PRIMARY KEY (`Id_k`);

--
-- Indexes for table `tbl_objekwis`
--
ALTER TABLE `tbl_objekwis`
  ADD PRIMARY KEY (`Id_obj`),
  ADD KEY `fk_obj_kategori` (`Id_k`);

--
-- Indexes for table `tbl_pesan`
--
ALTER TABLE `tbl_pesan`
  ADD PRIMARY KEY (`Id_pesan`),
  ADD KEY `fk_pesan_pengirim` (`Id_pengirim`),
  ADD KEY `fk_pesan_penerima` (`Id_penerima`);

--
-- Indexes for table `tbl_user`
--
ALTER TABLE `tbl_user`
  ADD PRIMARY KEY (`Id_user`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `tbl_galeri`
--
ALTER TABLE `tbl_galeri`
  MODIFY `Id_foto` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT for table `tbl_kategori`
--
ALTER TABLE `tbl_kategori`
  MODIFY `Id_k` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT for table `tbl_objekwis`
--
ALTER TABLE `tbl_objekwis`
  MODIFY `Id_obj` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT for table `tbl_pesan`
--
ALTER TABLE `tbl_pesan`
  MODIFY `Id_pesan` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- AUTO_INCREMENT for table `tbl_user`
--
ALTER TABLE `tbl_user`
  MODIFY `Id_user` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `tbl_galeri`
--
ALTER TABLE `tbl_galeri`
  ADD CONSTRAINT `fk_galeri_objek` FOREIGN KEY (`Id_objek`) REFERENCES `tbl_objekwis` (`Id_obj`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Constraints for table `tbl_objekwis`
--
ALTER TABLE `tbl_objekwis`
  ADD CONSTRAINT `fk_obj_kategori` FOREIGN KEY (`Id_k`) REFERENCES `tbl_kategori` (`Id_k`) ON UPDATE CASCADE;

--
-- Constraints for table `tbl_pesan`
--
ALTER TABLE `tbl_pesan`
  ADD CONSTRAINT `fk_pesan_penerima` FOREIGN KEY (`Id_penerima`) REFERENCES `tbl_user` (`Id_user`) ON DELETE CASCADE,
  ADD CONSTRAINT `fk_pesan_pengirim` FOREIGN KEY (`Id_pengirim`) REFERENCES `tbl_user` (`Id_user`) ON DELETE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
