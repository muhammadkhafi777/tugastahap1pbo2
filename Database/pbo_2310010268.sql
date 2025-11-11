-- phpMyAdmin SQL Dump
-- version 5.2.2
-- https://www.phpmyadmin.net/
--
-- Host: localhost
-- Generation Time: Nov 11, 2025 at 06:06 AM
-- Server version: 8.0.30
-- PHP Version: 8.1.10

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `pbo_2310010268`
--

-- --------------------------------------------------------

--
-- Table structure for table `divisi`
--

CREATE TABLE `divisi` (
  `id_divisi` int NOT NULL,
  `nama_divisi` varchar(100) COLLATE utf8mb4_general_ci NOT NULL,
  `keterangan` text COLLATE utf8mb4_general_ci
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `divisi`
--

INSERT INTO `divisi` (`id_divisi`, `nama_divisi`, `keterangan`) VALUES
(1, 'produksi', 'tim produksi'),
(2, 'Marketing', 'tim marketing'),
(3, 'IT', 'tim IT'),
(6, 'Penjualan', 'Tim Penjualan'),
(7, 'Finance', 'Tim Finance');

-- --------------------------------------------------------

--
-- Table structure for table `kehadiran`
--

CREATE TABLE `kehadiran` (
  `id_kehadiran` int NOT NULL,
  `id_pegawai` int DEFAULT NULL,
  `tanggal` date DEFAULT NULL,
  `status` enum('Hadir','Izin','Sakit','Alfa') COLLATE utf8mb4_general_ci DEFAULT 'Hadir'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `kehadiran`
--

INSERT INTO `kehadiran` (`id_kehadiran`, `id_pegawai`, `tanggal`, `status`) VALUES
(1, 1, '2025-11-11', 'Hadir'),
(2, 2, '2025-11-11', 'Izin'),
(3, 3, '2025-11-11', 'Alfa'),
(4, 4, '2025-11-11', 'Sakit');

-- --------------------------------------------------------

--
-- Table structure for table `pegawai`
--

CREATE TABLE `pegawai` (
  `id_pegawai` int NOT NULL,
  `nama_pegawai` varchar(100) COLLATE utf8mb4_general_ci NOT NULL,
  `jabatan` varchar(100) COLLATE utf8mb4_general_ci DEFAULT NULL,
  `id_divisi` int DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `pegawai`
--

INSERT INTO `pegawai` (`id_pegawai`, `nama_pegawai`, `jabatan`, `id_divisi`) VALUES
(1, 'Muhammad Khafi', 'Direktur', 3),
(2, 'zaini', 'HRD', 1),
(3, 'Ahmad', 'Staff', 2),
(4, 'Lionel', 'Staff', 2);

-- --------------------------------------------------------

--
-- Table structure for table `proyek`
--

CREATE TABLE `proyek` (
  `id_proyek` int NOT NULL,
  `nama_proyek` varchar(150) COLLATE utf8mb4_general_ci NOT NULL,
  `lokasi` varchar(150) COLLATE utf8mb4_general_ci DEFAULT NULL,
  `tanggal_mulai` date DEFAULT NULL,
  `tanggal_selesai` date DEFAULT NULL,
  `id_divisi` int DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `proyek`
--

INSERT INTO `proyek` (`id_proyek`, `nama_proyek`, `lokasi`, `tanggal_mulai`, `tanggal_selesai`, `id_divisi`) VALUES
(1, 'Maintance', 'Anjir Muara', '2025-11-11', '2025-11-19', 3),
(3, 'Upgrade Server', 'Banjarmasin', '2025-11-29', '2025-11-30', 2),
(4, 'Kampaye Sosial Media', 'Banjarbaru', '2025-11-30', '2025-11-30', 1),
(5, 'training internal', 'Kayutangi', '2025-12-04', '2025-12-14', 2);

-- --------------------------------------------------------

--
-- Table structure for table `tbl_absen`
--

CREATE TABLE `tbl_absen` (
  `absen_id` int NOT NULL,
  `pegawai_id` int NOT NULL,
  `tanggal` date NOT NULL,
  `jam_masuk` time DEFAULT NULL,
  `jam_pulang` time DEFAULT NULL,
  `status` enum('Hadir','Izin','Cuti','Alpha') COLLATE utf8mb4_general_ci DEFAULT 'Hadir',
  `keterangan` varchar(255) COLLATE utf8mb4_general_ci DEFAULT NULL,
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `tbl_absen`
--

INSERT INTO `tbl_absen` (`absen_id`, `pegawai_id`, `tanggal`, `jam_masuk`, `jam_pulang`, `status`, `keterangan`, `created_at`) VALUES
(1, 1, '2025-11-01', '08:00:00', '16:00:00', 'Hadir', '', '2025-11-10 11:42:19'),
(2, 2, '2025-11-01', NULL, NULL, 'Cuti', 'Cuti tahunan', '2025-11-10 11:42:19'),
(3, 1, '2025-11-02', '08:05:00', '16:10:00', 'Hadir', 'Telat 5 menit', '2025-11-10 11:42:19');

-- --------------------------------------------------------

--
-- Table structure for table `tbl_cuti`
--

CREATE TABLE `tbl_cuti` (
  `cuti_id` int NOT NULL,
  `pegawai_id` int NOT NULL,
  `jenis_cuti` varchar(50) COLLATE utf8mb4_general_ci NOT NULL,
  `tgl_mulai` date NOT NULL,
  `tgl_selesai` date NOT NULL,
  `lama_hari` int NOT NULL,
  `status` enum('pending','approved','rejected') COLLATE utf8mb4_general_ci DEFAULT 'pending',
  `catatan` text COLLATE utf8mb4_general_ci,
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `tbl_cuti`
--

INSERT INTO `tbl_cuti` (`cuti_id`, `pegawai_id`, `jenis_cuti`, `tgl_mulai`, `tgl_selesai`, `lama_hari`, `status`, `catatan`, `created_at`) VALUES
(1, 2, 'Cuti Tahunan', '2025-12-20', '2025-12-24', 5, 'approved', NULL, '2025-11-10 11:42:20'),
(2, 1, 'Cuti Sakit', '2025-10-03', '2025-10-05', 3, 'approved', NULL, '2025-11-10 11:42:20');

-- --------------------------------------------------------

--
-- Table structure for table `tbl_izin`
--

CREATE TABLE `tbl_izin` (
  `izin_id` int NOT NULL,
  `pegawai_id` int NOT NULL,
  `tgl_izin` date NOT NULL,
  `jam_mulai` time DEFAULT NULL,
  `jam_selesai` time DEFAULT NULL,
  `alasan` text COLLATE utf8mb4_general_ci,
  `status` enum('pending','approved','rejected') COLLATE utf8mb4_general_ci DEFAULT 'pending',
  `dokumen` varchar(255) COLLATE utf8mb4_general_ci DEFAULT NULL,
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `tbl_izin`
--

INSERT INTO `tbl_izin` (`izin_id`, `pegawai_id`, `tgl_izin`, `jam_mulai`, `jam_selesai`, `alasan`, `status`, `dokumen`, `created_at`) VALUES
(1, 1, '2025-11-05', '10:00:00', '12:00:00', 'Ambil berkas penting', 'approved', NULL, '2025-11-10 11:42:20'),
(2, 3, '2025-11-06', '09:00:00', '11:00:00', 'Kunjungan keluarga', 'pending', NULL, '2025-11-10 11:42:20');

-- --------------------------------------------------------

--
-- Table structure for table `tbl_kontrak`
--

CREATE TABLE `tbl_kontrak` (
  `kontrak_id` int NOT NULL,
  `pegawai_id` int NOT NULL,
  `tgl_mulai` date NOT NULL,
  `tgl_selesai` date NOT NULL,
  `tipe_kontrak` varchar(50) COLLATE utf8mb4_general_ci DEFAULT NULL,
  `status` enum('aktif','kadaluarsa','selesai') COLLATE utf8mb4_general_ci DEFAULT 'aktif',
  `keterangan` text COLLATE utf8mb4_general_ci,
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `tbl_kontrak`
--

INSERT INTO `tbl_kontrak` (`kontrak_id`, `pegawai_id`, `tgl_mulai`, `tgl_selesai`, `tipe_kontrak`, `status`, `keterangan`, `created_at`) VALUES
(1, 3, '2024-01-01', '2026-12-31', 'Kontrak 2 Tahun', 'aktif', NULL, '2025-11-10 11:42:20'),
(2, 1, '2020-01-01', '2025-12-31', 'Kontrak 5 Tahun', 'kadaluarsa', NULL, '2025-11-10 11:42:20');

-- --------------------------------------------------------

--
-- Table structure for table `tbl_login`
--

CREATE TABLE `tbl_login` (
  `login_id` int NOT NULL,
  `username` varchar(80) COLLATE utf8mb4_general_ci NOT NULL,
  `password_hash` varchar(255) COLLATE utf8mb4_general_ci NOT NULL,
  `role` enum('admin','operator','pegawai') COLLATE utf8mb4_general_ci NOT NULL DEFAULT 'pegawai',
  `pegawai_id` int DEFAULT NULL,
  `last_login` datetime DEFAULT NULL,
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `tbl_login`
--

INSERT INTO `tbl_login` (`login_id`, `username`, `password_hash`, `role`, `pegawai_id`, `last_login`, `created_at`) VALUES
(1, 'admin', '$2y$10$815lKuFEg4eu1tGJ5kIBoOF9y7DQvfbWiug5mDmkN.mkb2HNX6VYi', 'admin', NULL, NULL, '2025-11-10 11:42:19'),
(9, 'khafi', '$2y$10$AqbhNgSYuOWGkkMthuASDe2ecEyPWNzsMlcakGW4KON.yb69Opr0C', 'admin', 1, '2025-11-11 02:17:04', '2025-11-10 18:17:40');

-- --------------------------------------------------------

--
-- Table structure for table `tbl_mutasi`
--

CREATE TABLE `tbl_mutasi` (
  `mutasi_id` int NOT NULL,
  `pegawai_id` int NOT NULL,
  `unit_asal` varchar(100) COLLATE utf8mb4_general_ci DEFAULT NULL,
  `unit_tujuan` varchar(100) COLLATE utf8mb4_general_ci DEFAULT NULL,
  `jabatan_asal` varchar(100) COLLATE utf8mb4_general_ci DEFAULT NULL,
  `jabatan_baru` varchar(100) COLLATE utf8mb4_general_ci DEFAULT NULL,
  `tgl_mutasi` date DEFAULT NULL,
  `status` enum('pending','approved','rejected') COLLATE utf8mb4_general_ci DEFAULT 'pending',
  `alasan` text COLLATE utf8mb4_general_ci,
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `tbl_mutasi`
--

INSERT INTO `tbl_mutasi` (`mutasi_id`, `pegawai_id`, `unit_asal`, `unit_tujuan`, `jabatan_asal`, `jabatan_baru`, `tgl_mutasi`, `status`, `alasan`, `created_at`) VALUES
(1, 1, 'Pelayanan', 'Sekretariat', 'Staf Pelayanan', 'Staf Sekretariat', '2025-07-01', 'approved', 'Rotasi internal', '2025-11-10 11:42:20'),
(2, 2, 'Sekretariat', 'Pelayanan', 'Sekretaris', 'Staf Pelayanan', '2025-08-01', 'pending', 'Permintaan pegawai', '2025-11-10 11:42:20');

-- --------------------------------------------------------

--
-- Table structure for table `tbl_pegawai`
--

CREATE TABLE `tbl_pegawai` (
  `pegawai_id` int NOT NULL,
  `nip` varchar(50) COLLATE utf8mb4_general_ci DEFAULT NULL,
  `nama` varchar(150) COLLATE utf8mb4_general_ci NOT NULL,
  `tanggal_lahir` date DEFAULT NULL,
  `tanggal_masuk` date DEFAULT NULL,
  `jabatan` varchar(100) COLLATE utf8mb4_general_ci DEFAULT NULL,
  `unit` varchar(100) COLLATE utf8mb4_general_ci DEFAULT NULL,
  `email` varchar(100) COLLATE utf8mb4_general_ci DEFAULT NULL,
  `telepon` varchar(30) COLLATE utf8mb4_general_ci DEFAULT NULL,
  `alamat` text COLLATE utf8mb4_general_ci,
  `sisa_cuti` int DEFAULT '12',
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` timestamp NULL DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `tbl_pegawai`
--

INSERT INTO `tbl_pegawai` (`pegawai_id`, `nip`, `nama`, `tanggal_lahir`, `tanggal_masuk`, `jabatan`, `unit`, `email`, `telepon`, `alamat`, `sisa_cuti`, `created_at`, `updated_at`) VALUES
(1, '19870101-01', 'Andi Santoso', '1987-01-01', '2015-03-01', 'Staf Pelayanan', 'Kantor Kelurahan', 'andi.s@example.com', '081234567890', 'Jl. Mawar No.1', 12, '2025-11-10 11:42:19', NULL),
(2, '19900305-02', 'Siti Aminah', '1990-03-05', '2018-07-15', 'Sekretaris', 'Kantor Kelurahan', 'siti.a@example.com', '081298765432', 'Jl. Melati No.2', 10, '2025-11-10 11:42:19', NULL),
(3, '19851212-03', 'Budi Prasetyo', '1985-12-12', '2010-01-10', 'Kepala Seksi', 'Kantor Kelurahan', 'budi.p@example.com', '081377788899', 'Jl. Kenanga No.3', 15, '2025-11-10 11:42:19', NULL);

-- --------------------------------------------------------

--
-- Table structure for table `user`
--

CREATE TABLE `user` (
  `id_user` int NOT NULL,
  `username` varchar(50) COLLATE utf8mb4_general_ci NOT NULL,
  `password` varchar(100) COLLATE utf8mb4_general_ci NOT NULL,
  `nama_lengkap` varchar(100) COLLATE utf8mb4_general_ci DEFAULT NULL,
  `role` enum('admin','pegawai') COLLATE utf8mb4_general_ci DEFAULT 'pegawai'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `user`
--

INSERT INTO `user` (`id_user`, `username`, `password`, `nama_lengkap`, `role`) VALUES
(1, 'admin', 'admin', 'Adam', 'admin'),
(5, 'khafi', 'admin', 'Muhammad Khafii', 'admin');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `divisi`
--
ALTER TABLE `divisi`
  ADD PRIMARY KEY (`id_divisi`);

--
-- Indexes for table `kehadiran`
--
ALTER TABLE `kehadiran`
  ADD PRIMARY KEY (`id_kehadiran`),
  ADD KEY `id_pegawai` (`id_pegawai`);

--
-- Indexes for table `pegawai`
--
ALTER TABLE `pegawai`
  ADD PRIMARY KEY (`id_pegawai`),
  ADD KEY `id_divisi` (`id_divisi`);

--
-- Indexes for table `proyek`
--
ALTER TABLE `proyek`
  ADD PRIMARY KEY (`id_proyek`),
  ADD KEY `id_divisi` (`id_divisi`);

--
-- Indexes for table `tbl_absen`
--
ALTER TABLE `tbl_absen`
  ADD PRIMARY KEY (`absen_id`),
  ADD UNIQUE KEY `unik_absen_perhari` (`pegawai_id`,`tanggal`);

--
-- Indexes for table `tbl_cuti`
--
ALTER TABLE `tbl_cuti`
  ADD PRIMARY KEY (`cuti_id`),
  ADD KEY `fk_cuti_pegawai` (`pegawai_id`);

--
-- Indexes for table `tbl_izin`
--
ALTER TABLE `tbl_izin`
  ADD PRIMARY KEY (`izin_id`),
  ADD KEY `fk_izin_pegawai` (`pegawai_id`);

--
-- Indexes for table `tbl_kontrak`
--
ALTER TABLE `tbl_kontrak`
  ADD PRIMARY KEY (`kontrak_id`),
  ADD KEY `fk_kontrak_pegawai` (`pegawai_id`);

--
-- Indexes for table `tbl_login`
--
ALTER TABLE `tbl_login`
  ADD PRIMARY KEY (`login_id`),
  ADD UNIQUE KEY `username` (`username`),
  ADD KEY `fk_login_pegawai` (`pegawai_id`);

--
-- Indexes for table `tbl_mutasi`
--
ALTER TABLE `tbl_mutasi`
  ADD PRIMARY KEY (`mutasi_id`),
  ADD KEY `fk_mutasi_pegawai` (`pegawai_id`);

--
-- Indexes for table `tbl_pegawai`
--
ALTER TABLE `tbl_pegawai`
  ADD PRIMARY KEY (`pegawai_id`),
  ADD UNIQUE KEY `nip` (`nip`);

--
-- Indexes for table `user`
--
ALTER TABLE `user`
  ADD PRIMARY KEY (`id_user`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `divisi`
--
ALTER TABLE `divisi`
  MODIFY `id_divisi` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=8;

--
-- AUTO_INCREMENT for table `kehadiran`
--
ALTER TABLE `kehadiran`
  MODIFY `id_kehadiran` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=13;

--
-- AUTO_INCREMENT for table `pegawai`
--
ALTER TABLE `pegawai`
  MODIFY `id_pegawai` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT for table `proyek`
--
ALTER TABLE `proyek`
  MODIFY `id_proyek` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT for table `tbl_absen`
--
ALTER TABLE `tbl_absen`
  MODIFY `absen_id` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT for table `tbl_cuti`
--
ALTER TABLE `tbl_cuti`
  MODIFY `cuti_id` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- AUTO_INCREMENT for table `tbl_izin`
--
ALTER TABLE `tbl_izin`
  MODIFY `izin_id` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- AUTO_INCREMENT for table `tbl_kontrak`
--
ALTER TABLE `tbl_kontrak`
  MODIFY `kontrak_id` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- AUTO_INCREMENT for table `tbl_login`
--
ALTER TABLE `tbl_login`
  MODIFY `login_id` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=10;

--
-- AUTO_INCREMENT for table `tbl_mutasi`
--
ALTER TABLE `tbl_mutasi`
  MODIFY `mutasi_id` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- AUTO_INCREMENT for table `tbl_pegawai`
--
ALTER TABLE `tbl_pegawai`
  MODIFY `pegawai_id` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT for table `user`
--
ALTER TABLE `user`
  MODIFY `id_user` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=11;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `kehadiran`
--
ALTER TABLE `kehadiran`
  ADD CONSTRAINT `kehadiran_ibfk_1` FOREIGN KEY (`id_pegawai`) REFERENCES `pegawai` (`id_pegawai`);

--
-- Constraints for table `pegawai`
--
ALTER TABLE `pegawai`
  ADD CONSTRAINT `pegawai_ibfk_1` FOREIGN KEY (`id_divisi`) REFERENCES `divisi` (`id_divisi`);

--
-- Constraints for table `proyek`
--
ALTER TABLE `proyek`
  ADD CONSTRAINT `proyek_ibfk_1` FOREIGN KEY (`id_divisi`) REFERENCES `divisi` (`id_divisi`);

--
-- Constraints for table `tbl_absen`
--
ALTER TABLE `tbl_absen`
  ADD CONSTRAINT `fk_absen_pegawai` FOREIGN KEY (`pegawai_id`) REFERENCES `tbl_pegawai` (`pegawai_id`) ON DELETE RESTRICT ON UPDATE CASCADE;

--
-- Constraints for table `tbl_cuti`
--
ALTER TABLE `tbl_cuti`
  ADD CONSTRAINT `fk_cuti_pegawai` FOREIGN KEY (`pegawai_id`) REFERENCES `tbl_pegawai` (`pegawai_id`) ON DELETE RESTRICT ON UPDATE CASCADE;

--
-- Constraints for table `tbl_izin`
--
ALTER TABLE `tbl_izin`
  ADD CONSTRAINT `fk_izin_pegawai` FOREIGN KEY (`pegawai_id`) REFERENCES `tbl_pegawai` (`pegawai_id`) ON DELETE RESTRICT ON UPDATE CASCADE;

--
-- Constraints for table `tbl_kontrak`
--
ALTER TABLE `tbl_kontrak`
  ADD CONSTRAINT `fk_kontrak_pegawai` FOREIGN KEY (`pegawai_id`) REFERENCES `tbl_pegawai` (`pegawai_id`) ON DELETE RESTRICT ON UPDATE CASCADE;

--
-- Constraints for table `tbl_login`
--
ALTER TABLE `tbl_login`
  ADD CONSTRAINT `fk_login_pegawai` FOREIGN KEY (`pegawai_id`) REFERENCES `tbl_pegawai` (`pegawai_id`) ON DELETE SET NULL ON UPDATE CASCADE;

--
-- Constraints for table `tbl_mutasi`
--
ALTER TABLE `tbl_mutasi`
  ADD CONSTRAINT `fk_mutasi_pegawai` FOREIGN KEY (`pegawai_id`) REFERENCES `tbl_pegawai` (`pegawai_id`) ON DELETE RESTRICT ON UPDATE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
