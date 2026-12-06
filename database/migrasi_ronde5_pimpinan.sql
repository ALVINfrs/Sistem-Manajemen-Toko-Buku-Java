-- ============================================================
-- Migrasi Ronde 5: peran Pimpinan (read-only + tanda tangan laporan)
-- Jalankan sekali pada database yang sudah ada:
--   mysql -u root db_toko_buku < database/migrasi_ronde5_pimpinan.sql
-- Tidak menambah tabel baru; hanya memperluas enum role dan seed akun.
-- ============================================================

ALTER TABLE users
    MODIFY COLUMN role ENUM('Admin','Kasir','Pimpinan') NOT NULL;

INSERT IGNORE INTO users (username, password, nama_lengkap, role)
VALUES ('pimpinan', SHA2('pimpinan123', 256), 'Pimpinan Toko', 'Pimpinan');
