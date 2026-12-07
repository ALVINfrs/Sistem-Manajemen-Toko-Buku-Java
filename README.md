# 📚 Sistem Informasi Manajemen Toko Buku — CV. Almira Jaya Abadi

<div align="center">

![Java](https://img.shields.io/badge/Java-11%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Swing](https://img.shields.io/badge/GUI-Java%20Swing-007396?style=for-the-badge&logo=java&logoColor=white)
![Style](https://img.shields.io/badge/UI_Style-Neobrutalism-FFE600?style=for-the-badge&logo=artstation&logoColor=black)
![Database](https://img.shields.io/badge/Database-MySQL%20%2F%20MariaDB-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Build](https://img.shields.io/badge/Build-Apache%20Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)
![Reporting](https://img.shields.io/badge/Reporting-JasperReports%206.21-00599C?style=for-the-badge&logo=databricks&logoColor=white)
![Tests](https://img.shields.io/badge/Unit%20Tests-87%20passed-brightgreen?style=for-the-badge)
![License](https://img.shields.io/badge/License-Academic%20KKP-brightgreen?style=for-the-badge)

<p align="center">
  <b>Aplikasi Desktop ERP & Point of Sale (POS) Toko Buku Berbasis Java Swing Modern</b>
  <br />
  <i>Master data & inventaris, POS kasir, pembelian, retur, dashboard eksekutif, 7 laporan JasperReports, dan pengarsipan laporan dengan tanda tangan dua tahap (Admin mengajukan, Pimpinan menyetujui) — tanpa tabel database baru.</i>
</p>

---

</div>

## 📑 Daftar Isi

- [📖 1. Tentang Proyek & Latar Belakang](#-1-tentang-proyek--latar-belakang)
- [🎯 2. Tujuan & Manfaat Sistem](#-2-tujuan--manfaat-sistem)
- [🎨 3. Desain UI Neobrutalism Modern](#-3-desain-ui-neobrutalism-modern)
- [✨ 4. Fitur Utama & Modul Sistem (Update Terbaru)](#-4-fitur-utama--modul-sistem-update-terbaru)
- [👥 5. Role & Hak Akses (RBAC Matrix)](#-5-role--hak-akses-rbac-matrix)
- [🏗️ 6. Arsitektur & Tech Stack](#️-6-arsitektur--tech-stack)
- [📁 7. Struktur Direktori Proyek](#-7-struktur-direktori-proyek)
- [💻 8. Prasyarat Sistem (Prerequisites)](#-8-prasyarat-sistem-prerequisites)
- [🛠️ 9. Panduan Instalasi & Setup Database](#️-9-panduan-instalasi--setup-database)
- [🚀 10. Cara Menjalankan Aplikasi](#-10-cara-menjalankan-aplikasi)
- [🔑 11. Kredensial Akun Default](#-11-kredensial-akun-default)
- [🧪 12. Alur Pengujian Cepat (Quick Testing Workflow)](#-12-alur-pengujian-cepat-quick-testing-workflow)
- [❓ 13. Solusi Kendala Umum (Troubleshooting & FAQ)](#-13-solusi-kendala-umum-troubleshooting--faq)
- [📂 14. Dokumentasi Terkait](#-14-dokumentasi-terkait)
- [👨‍💻 15. Tim Pengembang & Lisensi](#-15-tim-pengembang--lisensi)

---

## 📖 1. Tentang Proyek & Latar Belakang

**Sistem Informasi Manajemen Toko Buku CV. Almira Jaya Abadi** adalah sistem aplikasi desktop komprehensif yang dirancang untuk mengotomatisasi seluruh siklus operasional bisnis ritel buku dan alat tulis. Mulai dari rantai pasok pengadaan (*supply chain purchasing*), pengelolaan katalog buku dan inventaris multi-kategori, sistem kasir pintar (*Point of Sale*), penanganan retur penjualan, hingga analitik omzet, pelaporan laba rugi berkala, dan pengarsipan laporan resmi dengan **tanda tangan dua tahap**: Admin mengajukan tanda tangan pada blok kiri PDF, kemudian Pimpinan memeriksa dan menyetujui pada blok kanan PDF.

Aplikasi ini dikembangkan untuk menggantikan pencatatan manual berbasis buku besar / spreadsheet yang rentan terhadap:

- Ketidakcocokan stok fisik buku dengan catatan penjualan.
- Kerumitan dalam menghitung potongan diskon persen dan nominal saat transaksi ramai.
- Ketiadaan bukti struk resmi yang cepat bagi pelanggan.
- Kesulitan dalam melacak riwayat transaksi lama dan penanganan retur buku rusak/salah.
- Lambatnya proses rekapitulasi laporan pendapatan dan laba kotor toko buku setiap akhir bulan.
- Tidak adanya bukti persetujuan formal (tanda tangan) pada dokumen laporan yang diedarkan ke pimpinan.

Perkembangan fitur terakhir (termasuk yang dibahas panjang di Bagian 4) adalah **arsip tanda tangan laporan**: sebelum fitur ini laporan hanya bisa di-preview/diekspor. Sekarang setiap laporan dapat diajukan Admin, disetujui Pimpinan dengan gambar tanda tangan mouse, dan tersimpan sebagai satu file PDF final berisi dua tanda tangan di folder `arsip/laporan/` — status pengajuan disimpan di file sidecar `.properties`, **tanpa menambah tabel/kolom database apa pun**.

---

## 🎯 2. Tujuan & Manfaat Sistem

Sistem ini didesain secara spesifik untuk memberikan dampak nyata bagi operasional toko:

1. **⚡ Efisiensi Transaksi Kasir (POS Super Cepat):**
   Mendukung pencarian buku secara instan, pemilihan kuantitas fleksibel, diskon otomatis, multi-metode pembayaran (Tunai, Transfer Bank, QRIS), dan cetak struk belanja thermal berstandar 42 karakter.
2. **📦 Kontrol Inventaris yang Akurat (ACID-Compliant):**
   Stok buku otomatis berkurang saat penjualan, otomatis bertambah saat pembelian/restock dari supplier, dan kembali pulih saat terjadi retur penjualan.
3. **📊 Visibilitas Performa Bisnis Real-Time (Executive Dashboard):**
   Dashboard umum untuk Admin/Kasir dan dashboard khusus Pimpinan menampilkan KPI, grafik tren, status tanda tangan 7 jenis laporan, daftar pengajuan yang menunggu persetujuan, dan tanda tangan terbaru.
4. **✍️ Kepatuhan Administrasi & Audit (Tanda Tangan Dua Tahap):**
   Laporan resmi melewati dua lapis persetujuan visual: Admin mengajukan (blok kiri, “Diajukan oleh, Admin”) dan Pimpinan menyetujui (blok kanan, “Disetujui oleh, Pimpinan”). PDF final yang sama dipakai untuk pengajuan dan hasil akhir, dilengkapi arsip sidecar yang dapat diaudit isinya.
5. **🔒 Keamanan Berjenjang (Role-Based Access Control & Hashing):**
   Tiga tingkat wewenang — **Admin** (kendali operasional penuh + mengajukan TTD), **Pimpinan** (dashboard eksekutif + menyetujui TTD), dan **Kasir** (terisolasi hanya untuk operasional kasir dan riwayat pribadi) — serta enkripsi sandi SHA-256.
6. **📑 Pelaporan Profesional (JasperReports Engine):**
   Menyediakan format laporan resmi yang dapat difilter berdasarkan rentang tanggal/jenis barang, diarsipkan bertanda tangan, diekspor ke PDF, atau diekspor ke Excel.

---

## 🎨 3. Desain UI Neobrutalism Modern

Sistem ini mengusung bahasa visual **Neobrutalism** yang diimplementasikan di atas engine **FlatLaf**:

- **Border Hitam Tegas + Hard Shadow:** Border 2–4px solid hitam, bayangan offset tanpa blur (`NeoShadowBorder`), dan `arc 0` di seluruh komponen (tanpa rounded corner).
- **Palet Warna Berani (Ronde 6–7):**
  - `BRAND_MAROON`: Maroon Logo (`#7A0B2E`)
  - `BRAND_TEAL`: Teal Logo (`#00A7C4`)
  - `BACKGROUND`: Cream Hangat (`#FFFBEA`)
  - `SURFACE`: Putih Bersih (`#FFFFFF`)
  - `PRIMARY`: Coral Pop (`#FF5A5F`), `SECONDARY`: Cobalt (`#4D9DE0`)
  - `SUCCESS`: Teal Mint (`#2EC4B6`), `WARNING`: Kuning (`#FFB703`), `DANGER`: Merah (`#E63946`)
  - `INK`: Hitam Pekat (`#000000`)
- **Tipografi Display + Aksen Mono:** Judul memakai *Arial Black*/*Bahnschrift*/*Segoe UI Black*; aksen label memakai *Consolas*/*Cascadia Mono*; teks body memakai *Segoe UI* (semua font sistem, tanpa file font tambahan).
- **Motion System Ringan (`util.Motion`):** Animasi berbasis `javax.swing.Timer` + easing (stagger entrance, press feedback, shake error, curtain wipe) tanpa dependency animasi baru.
- **Tiga Layar Pertama Redesign (Ronde 6):** Splash 900×560 dengan ticker + 5 segmen progress + shape drift; Login 1080×680 split-screen maroon/cream; Register halaman penuh teal/cream dalam window yang sama.
- **Shell Internal Neobrutalism (Ronde 7):** Sidebar maroon 240px, konten cream, dan top bar cream; menu aktif teal dengan border hitam + hard shadow; transisi modul fade + slide 160ms tanpa animasi berlebihan.
- **Shared Skin Internal:** `NeoPageHeader` (kicker mono + judul display + subtitle), `NeoFormStyle` (field, combo, card, label, tombol), `NeoTableStyle` (header hitam + baris cream/putih), `NeoChartStyle`, `NeoButton`, dan `SidebarButton` dipakai konsisten di seluruh halaman internal.
- **Dashboard Hybrid Editorial:** Hero omzet maroon dengan aksen kuning, kartu KPI, dua chart, dan tabel; chart memakai axis hitam tebal, bar flat + outline, serta hard shadow.
- **Top Bar Dinamis:** Dilengkapi jam digital *live second counter*, tanggal format bahasa Indonesia, badge status peran; untuk Pimpinan ditambah **tombol lonceng Notifikasi** berisi jumlah pengajuan tanda tangan yang menunggu persetujuan.

---

## ✨ 4. Fitur Utama & Modul Sistem (Update Terbaru)

Berikut adalah rincian fungsionalitas modul-modul yang telah selesai dibangun dan teruji pada source code:

### 1. 📊 Dashboard Umum (`FormDashboard`) — Admin & Kasir

- **Hero Omzet + Tiga KPI:**
  - 💰 *Omzet Hari Ini*: hero maroon dengan aksen kuning, akumulasi pendapatan kotor hari ini dalam format Rupiah.
  - 🧾 *Transaksi Hari Ini*: jumlah nota transaksi yang berhasil diselesaikan hari ini.
  - 📦 *Item Terjual Hari Ini*: total item barang (buku maupun ATK) yang terjual hari ini.
  - ⚠️ *Stok Menipis*: jumlah varian barang yang memiliki stok $\le 5$ pcs.
- **Visualisasi Grafik Neobrutalism:**
  - 📈 *Grafik Tren Omzet 7 Hari*: bar chart pendapatan harian selama sepekan.
  - 🏆 *Top 5 Barang Terlaris*: bar chart peringkat barang yang paling banyak terjual bulan ini.
  - Axis hitam tebal, bar flat dengan outline hitam, grid tipis, dan hard shadow; empty state tetap menampilkan panel chart dengan subtitle informatif.
- **Watchlist Stok Kritis:** Tabel peringatan cepat di bagian bawah dashboard yang menampilkan daftar barang dengan stok kritis beserta tombol pengingat restock.

---

### 2. 🧭 Dashboard Pimpinan (`FormDashboardPimpinan`) — Khusus Pimpinan

Begitu Pimpinan login, `MenuUtama` langsung menampilkan dashboard khusus ini (bukan dashboard umum):

- **Badge Periode Data:** Bulan data terakhir yang tersedia di database beserta tanggal acuannya.
- **Hero Omzet Bulan Data Terakhir** + 4 KPI: Laba Kotor, Transaksi, Item Terjual, Stok Menipis.
- **Dua Grafik:** *Omzet 30 Hari* (30 hari yang berakhir pada tanggal transaksi terakhir) dan *Top 5 Buku* terlaris bulan data terakhir.
- **Chips Status Tanda Tangan:** Status 7 jenis laporan pada bulan data terakhir — chip hijau bertanda ✓ bila sudah disetujui (`sudahDisetujui`), chip kuning bila belum. Data Master dinilai dari gabungan Buku + ATK yang keduanya disetujui.
- **Panel “Menunggu Persetujuan”:** Daftar pengajuan tanda tangan Admin yang masih `MENUNGGU` (dari `PendingTtdHelper.hitungPengajuanMenunggu()`), lengkap dengan kolom **Diajukan Oleh**. Baris dipilih lalu tombol **Periksa** membuka Form Laporan yang sesuai. Bila kosong tampil teks “Tidak ada pengajuan yang menunggu.”
- **Panel “Tanda Tangan Terbaru”:** Maksimal 5 persetujuan terakhir (`daftarDisetujui()`), kolom Jenis/Filter/Pimpinan/Waktu; klik ganda atau tombol **Buka PDF** membuka arsip PDF finalnya.

---

### 3. 💳 Point of Sale (POS) Penjualan Pintar (`FormPenjualan`)

- **Pencarian Barang Real-time:** Cari instan berdasarkan kode, nama, maupun penulis; hasil campur Buku + ATK dengan kolom Jenis dan tampilan satuan (mis. `2 pak`).
- **Keranjang Belanja Dinamis:** Tambah/kurang kuantitas, hapus item, dan proteksi otomatis agar kasir tidak dapat menginput kuantitas melebihi stok yang tersedia di rak.
- **Sistem Diskon Fleksibel:**
  - Diskon persen (%) bebas untuk semua role, dihitung dari subtotal sebelum potongan.
  - Kolom input potongan nominal (Rp) untuk diskon promo khusus/spesial; total = (subtotal − persen%) − nominal.
- **Multi-Metode Pembayaran:** Pilihan pembayaran fleksibel:
  - 💵 **Tunai**: Validasi nominal bayar $\ge$ total belanja dengan perhitungan kembalian otomatis.
  - 💳 **Transfer Bank**: Pembayaran non-tunai via transfer rekening.
  - 📱 **QRIS**: Pembayaran instan via barcode QRIS.
- **Penomoran Nota Unik:** Auto-generate nomor transaksi berformat `NJ-YYYYMMDD-NNNN` (contoh: `NJ-20260923-0001`).
- **Integritas Stok ACID:** Eksekusi database berbasis *transaction rollback*; jika simpan nota gagal, kuantitas stok dijamin tidak berkurang sepihak.

---

### 4. 🧾 Dialog Struk Belanja & Thermal Printing (`StrukDialog`)

- **Pratinjau Struk Kasir:** Tampilan kertas struk Neobrutalism berformat standar kasir toko buku (lebar 42 karakter).
- **Rincian Transaksi Lengkap:** Mencantumkan header toko, nama kasir bertugas, detail item, baris diskon persen dan potongan, rincian pembayaran, kembalian, dan ucapan terima kasih.
- **Dukungan Cetak Thermal Langsung:** Tombol *Cetak Struk* terhubung langsung dengan dialog pencetakan printer sistem (`java.awt.print.PrinterJob`) untuk printer kasir thermal 58mm/80mm.
- **Salin Teks Struk:** Tombol *Salin Struk* untuk mencadangkan teks struk ke clipboard sistem secara instan.

---

### 5. 📜 Riwayat Transaksi & Audit Nota (`FormRiwayat`)

- **Log Nota Penjualan:** Melihat seluruh daftar transaksi penjualan yang telah dibukukan.
- **Filter Fleksibel:** Filter rentang tanggal menggunakan kalender interaktif *LGoodDatePicker* serta pencarian cepat berdasarkan nomor nota atau nama kasir.
- **Isolasi Role Kasir:** Jika kasir yang login membuka menu ini, sistem secara otomatis menyaring riwayat sehingga kasir hanya dapat melihat transaksi yang ditanganinya sendiri (privasi data).
- **Cetak Ulang Struk:** Klik ganda baris nota untuk membuka kembali dialog cetak struk dari transaksi yang sudah lewat.

---

### 6. 🔄 Modul Retur Barang (`FormRetur`)

- **Validasi Integritas Nota:** Kasir/Admin menginput nomor nota penjualan; sistem memverifikasi keabsahan nota dan memuat item-item yang dibeli pada nota tersebut.
- **Proteksi Kuantitas Retur:** Kuantitas buku yang diretur tidak boleh melebihi kuantitas pembelian awal.
- **Pemulihan Stok Otomatis:** Ketika retur disimpan, stok buku terkait pada database otomatis bertambah kembali ke inventaris.
- **Penomoran Retur Unik:** Auto-generate nomor dokumen retur berformat `RT-YYYYMMDD-NNNN`.
- **Rincian:** Tab *Input Retur* (pilih nota → pilih item → Qty Retur + Alasan, nominal refund terhitung otomatis) dan tab *Riwayat Retur* (daftar retur + tombol Cetak Ulang bukti retur).

---

### 7. 📥 Pengadaan & Pembelian / Restock (`FormPembelian`)

- **Pembelian Multi-Item dari Supplier:** Pilih supplier resmi, tentukan buku/ATK yang dipesan, kuantitas beli, dan harga beli grosir.
- **Penambahan Stok Otomatis:** Menyimpan faktur pembelian akan secara otomatis menambah stok barang di sistem inventaris.
- **Penomoran Faktur Unik:** Auto-generate nomor faktur pembelian berformat `FB-YYYYMMDD-NNNN`.
- **Riwayat Faktur:** Tab *Riwayat Faktur* dengan filter periode + pencarian; klik ganda baris membuka **Faktur Pembelian Formal** (`FakturPembelianFormalDialog`, template `faktur_pembelian.jrxml`) yang dapat dicetak (Cetak) atau diekspor ke PDF.

---

### 8. 🗄️ Manajemen Master Data Terpadu (CRUD + Live Filter)

- **Master Buku (`FormBuku`):** Kelola kode buku, judul, pengarang, penerbit, kategori, harga beli, harga jual, dan stok awal.
- **Master Kategori (`FormKategori`):** Kelola kategori rak buku (Fiksi, Non-Fiksi, Pendidikan, Anak, Komik, dll) beserta deskripsinya.
- **Master Penerbit (`FormPenerbit`):** Kelola data rekanan penerbit buku, alamat kantor, dan kontak penanggung jawab.
- **Master Supplier (`FormSupplier`):** Kelola rekanan distributor dan grosir pemasok buku.
- **Master ATK (`FormAtk`):** Kelola barang alat tulis kantor (kode, nama, kategori, satuan, harga, stok).
- **Master User (`FormUser`):** Kelola data login seluruh staf (Admin / Kasir / Pimpinan), reset kata sandi, dan status akun (khusus Admin).

---

### 9. 📑 7 Jenis Laporan Eksekutif JasperReports (`FormLaporan`)

Sistem terintegrasi dengan JasperReports 6.21 untuk menyusun laporan formal dengan filter periode tanggal plus filter jenis barang (Semua/Buku/ATK) untuk laporan berbasis barang:

1. 📦 **Laporan Data Master Barang:** Katalog seluruh inventaris (buku + ATK) dengan kolom Jenis, harga, dan stok saat ini.
2. 💵 **Laporan Penjualan:** Rekapitulasi penjualan per rentang tanggal beserta nama kasir, metode bayar, dan kolom Diskon.
3. 📊 **Laporan Laba Kotor / Margin:** Rincian modal vs omset per item (dengan kolom Jenis) beserta margin persen.
4. 📈 **Laporan Pendapatan & Laba:** Analisis keuntungan per item (dengan kolom Jenis):

   $$\text{Laba} = (\text{Harga Jual} - \text{Harga Beli}) \times \text{Qty Terjual}$$

5. 🚚 **Laporan Pembelian:** Rekapitulasi belanja stok ke supplier per periode.
6. 🤝 **Laporan Pengadaan Supplier:** Total belanja dan volume per mitra supplier.
7. ↩️ **Laporan Retur Penjualan:** Daftar retur per periode beserta refund dana.

Laporan Buku Terlaris dan Stok Menipis tidak lagi di menu laporan — keduanya tampil live di Dashboard. Di dalam Form Laporan tersedia 4 kartu KPI, tab **Tabel Data Preview** dan **Kurva & Grafik Visual** (JFreeChart), tombol **Pratinjau PDF** (JasperViewer), **Export PDF**, dan **Export Excel (.xlsx)**. Kasir hanya dapat membuka laporan Penjualan dan Retur. Alur tanda tangan dua tahap di halaman yang sama dibahas tuntas pada fitur berikutnya.

---

### 10. ✍️ Tanda Tangan Laporan Dua Tahap (Admin Mengajukan, Pimpinan Menyetujui)

Fitur terbaru dan terpenting pada rilis ini: setiap laporan dapat **diarsipkan dengan dua tanda tangan gambar** yang digambar langsung dengan mouse — tanpa form/menu baru, tanpa tabel database baru, dan tanpa mengubah perilaku Kasir.

#### 10.1 Prinsip Alur

```text
Admin (Form Laporan)
  └─ Ajukan TTD  -> gambar TTD Admin (blok kiri) -> PDF pengajuan + sidecar MENUNGGU
        │
        ├─ (opsional) Ajukan Ulang  -> pengajuan lama menjadi DIGANTIKAN (disembunyikan)
        ▼
Pimpinan (notifikasi + tab Persetujuan TTD)
  └─ Setujui & Tandatangani -> gambar TTD Pimpinan (blok kanan)
        -> PDF yang SAMA ditulis ulang dari data terbaru -> sidecar DISETUJUI
```

- **Hanya Admin** yang boleh mengajukan tanda tangan (mewakili Kasir); Kasir tidak berubah sama sekali.
- **Pimpinan wajib lewat pengajuan Admin** — tombol tanda tangan langsung Pimpinan sudah dihapus; tidak ada jalur TTD langsung.
- Pimpinan selalu menyetujui **data terbaru** pada periode yang sama (bukan snapshot), karena PDF di-export ulang saat persetujuan.
- Tidak ada alur tolak/perbaiki. Selama status `MENUNGGU`, Admin bebas **Ajukan Ulang**.

#### 10.2 Tab & Banner per Role (di dalam Form Laporan yang sama)

| Role | Tab pada Form Laporan | Banner status TTD |
|---|---|---|
| **Kasir** | Tabel Data Preview, Kurva & Grafik Visual (2 tab, tidak berubah) | Disembunyikan |
| **Admin** | Tabel, Kurva, **Menunggu Pimpinan**, **Arsip TTD** (4 tab) | “Belum diajukan ke Pimpinan” + tombol **Ajukan TTD** → “Menunggu persetujuan Pimpinan — diajukan …” + **Ajukan Ulang** → “Sudah disetujui Pimpinan …” + **Buka PDF** |
| **Pimpinan** | Tabel, Kurva, **Persetujuan TTD**, **Riwayat TTD** (4 tab) | “Pengajuan Admin … menunggu persetujuan” / “Sudah disetujui pada …” + **Buka PDF**; tanpa pengajuan tampil “Belum ada pengajuan Admin untuk laporan ini” dan tombol disembunyikan |

- Tab **Menunggu Pimpinan / Persetujuan TTD**: tabel pengajuan berstatus `MENUNGGU` (deduplikasi satu kunci = satu baris terbaru) dengan tombol **Buka PDF**, **Ajukan Ulang** (Admin) / **Setujui & Tandatangani** (Pimpinan), dan **Segarkan**. Menekan aksi utama memuat dulu data pengajuan terkait ke form utama (`terapkanPengajuan`) supaya yang dilihat/ditandatangani adalah data terbaru.
- Tab **Arsip TTD / Riwayat TTD**: tabel arsip berstatus `DISETUJUI` (termasuk arsip lama).
- Status **`DIGANTIKAN` tidak pernah tampil** di tab mana pun.
- **Data Master Barang** diperlakukan sebagai dua pengajuan terpisah (filter **Buku** dan **ATK**, snapshot tanpa periode). Filter gabungan **Semua** hanya menampilkan status gabungan Buku/ATK dan tidak bisa diajukan — Admin harus memilih filter Buku atau ATK terlebih dahulu.
- Syarat tombol Ajukan aktif (`bisaAjukanSaatIni`): role Admin, data tidak kosong, bukan Data Master “Semua”, dan belum ada arsip `DISETUJUI` untuk kunci yang sama.

#### 10.3 Dialog Menggambar Tanda Tangan (`TandaTanganDialog` + `SignaturePad`)

- Dialog yang sama dipakai dua peran dengan teks berbeda: mode **Admin** berjudul “Ajukan Tanda Tangan” (tombol **Ajukan**, baris “Admin”), mode **Pimpinan** berjudul “Periksa & Tandatangani” (tombol **Tandatangani**, baris “Pimpinan”). Constructor lama tetap ada (default Pimpinan) untuk kompatibilitas.
- Kanvas `SignaturePad` mendukung goresan mouse dengan pilihan **warna** (hitam/biru/merah), **ketebalan pena** (spinner 1–8), **Hapus**, dan **Urungkan** (undo per goresan).
- Kanvas boleh kosong, tetapi wajib dikonfirmasi lewat dialog “Tanda tangan masih kosong. Tetap …?” — hasil `getTtdPng()` null bila kosong, dan PDF tetap valid (blok gambar kosong).

#### 10.4 Blok Tanda Tangan pada PDF (7 template `lap_*.jrxml`)

Setiap template laporan kini memiliki dua blok tanda tangan di *summary band*:

| Blok | Isi |
|---|---|
| **Kiri — pengajuan** | Baris tanggal “KOTA, tanggal pengajuan”, label “Diajukan oleh,”, kata “Admin”, gambar TTD Admin (`TTD_ADMIN_IMAGE`, x=40), nama Admin dalam kurung |
| **Kanan — persetujuan** | Baris tanggal persetujuan bila sudah disetujui; selama menunggu tampil teks kecil merah **“MENUNGGU PERSETUJUAN PIMPINAN”**; label “Disetujui oleh,”, kata “Pimpinan”, gambar TTD Pimpinan (`TTD_IMAGE`, x=335), nama Pimpinan dalam kurung |

- Parameter baru: `ADMIN`, `TGL_ADMIN`, `TTD_ADMIN_IMAGE`, `STATUS_PIMPINAN` — `ReportHelper.fill()` memberi default aman (`""`/`null`) sehingga pemanggilan lama tidak error.
- **Tampilan lama dipertahankan** saat `ADMIN` masih kosong (belum ada pengajuan): kiri tetap “Dibuat Oleh, / Kasir / Petugas Admin / ( PETUGAS )”. Jadi Pratinjau/Export sebelum pengajuan tampil seperti semula.
- `buildParams` mengenal tiga kondisi arsip: belum ada arsip, `MENUNGGU` (kanan menampilkan teks menunggu, gambar Pimpinan dikosongkan), dan `DISETUJUI` (kedua gambar + kedua tanggal tampil).
- Template `faktur_pembelian.jrxml` tidak diubah.

#### 10.5 Mekanisme Satu File PDF per Pengajuan

- Pengajuan Admin: PDF dibuat ke `ttdStore.pdfTarget(data)`, gambar Admin disimpan sebagai `<nama-pdf>_admin.png`, lalu sidecar ditulis. **Baru setelah sidecar baru aman**, pengajuan `MENUNGGU` lama untuk kunci yang sama ditandai `DIGANTIKAN` secara *best-effort* (`tandaiDigantikan` di luar blok kritis) — kegagalan di tengah tidak menghilangkan pengajuan aktif.
- Persetujuan Pimpinan: **tidak pernah** memanggil `pdfTarget()` (path akan berubah karena waktu berubah). PDF di-export ulang dari data terbaru ke file temporer `<nama>.pdf.tmp`, gambar Pimpinan disimpan dengan nama lama `<nama>.png`, lalu `Files.move(..., REPLACE_EXISTING)` menggantikan PDF pengajuan, dan sidecar yang sama ditulis ulang menjadi `DISETUJUI` (termasuk memperbarui `jumlah_data` dan `total_finansial` ke nilai terbaru). Bila move/gagal tulis di tengah, pengajuan tetap `MENUNGGU` dan dapat diulang; PDF final yang sudah valid tidak ikut dihapus.

#### 10.6 Arsip Filesystem (Sidecar `.properties`) — Tanpa Perubahan Database

Arsip berada di `arsip/laporan/YYYY/MM/` (relatif terhadap *user.dir* saat aplikasi dijalankan), dengan nama dasar `TTD_<JENIS>_<dari>_<sampai>_<yyyyMMdd-HHmmss-SSS>`:

| Berkas | Isi |
|---|---|
| `<nama>.pdf` | Dokumen laporan (pengajuan, lalu ditimpa menjadi final saat disetujui) |
| `<nama>.properties` | Sidecar metadata (UTF-8) |
| `<nama>_admin.png` | Gambar tanda tangan Admin |
| `<nama>.png` | Gambar tanda tangan Pimpinan (nama lama dipertahankan agar arsip lama tetap terbaca) |

Kunci sidecar: `kunci`, `jenis`, `filter`, `periode_dari`, `periode_sampai`, `jumlah_data`, `total_finansial`, `pimpinan`, `status`, `admin`, `waktu`, `waktu_admin`, `file_pdf`, `file_ttd_png`, `file_ttd_admin_png`.

- **Status**: `MENUNGGU` (diajukan Admin, `waktu` approval masih kosong, waktu acuan arsip = `waktu_admin`), `DISETUJUI` (final, waktu acuan = `waktu`), `DIGANTIKAN` (digantikan Ajukan Ulang, disembunyikan dari UI).
- **Kompatibilitas mundur**: sidecar lama tanpa `status`/`admin`/`waktu_admin`/`file_ttd_admin_png` terbaca sebagai `DISETUJUI`; `bacaSatu` hanya mewajibkan `kunci`. `getWaktuArsip()` memakai `waktuAdmin` untuk `MENUNGGU`, selain itu `waktu`, dengan fallback satu sama lain.
- Store menyediakan `cariAktif`, `cariMenunggu`, `sudahDisetujui` (`sudahTtd` lama kini mendelegasikan ke sini), `daftarMenunggu` (terbaru per kunci), `daftarDisetujui`, dan `tandaiDigantikan`.
- **Tidak ada migrasi database**: tidak ada tabel/kolom baru; jumlah baris `users/buku/penjualan/pembelian/retur` tidak berubah oleh fitur ini. Folder `arsip/` terdaftar di `.gitignore` (generated), sama seperti artefak build.

#### 10.7 Notifikasi Pimpinan = Daftar Menunggu

- `PendingTtd` diperluas (`kunci`, `admin`, `waktuPengajuan`, `filePdf`, `fromRiwayat`), dan `PendingTtdHelper.hitungPengajuanMenunggu()` menjadi satu-satunya sumber daftar lonceng — angka lonceng dan isi dialog selalu sama, termasuk sesudah Ajukan Ulang.
- Dialog notifikasi berjudul **“Pengajuan Menunggu Persetujuan”** dengan kolom Jenis/Periode/Filter/Jumlah/Total/**Diajukan Oleh**; memilih baris membuka Form Laporan terkait.
- Helper sesi: `Sesi.bisaMengajukanTtd()` = Admin, `Sesi.bisaMenyetujuiTtd()` = Pimpinan (`bisaTandaTangan()` lama dipertahankan untuk kompatibilitas test).
- Dashboard Pimpinan (Bagian 4.2) memakai sumber yang sama untuk panel “Menunggu Persetujuan”.

---

### 11. 🔐 Keamanan, Autentikasi & Profil Pengguna

- **Enkripsi Sandi SHA-256:** Password disimpan dalam bentuk hash heksadesimal lowercase (`util.HashUtil`), bukan plain text.
- **Registrasi Mandiri Kasir (`RegisterPage`):** Calon staf kasir mendaftar dari tombol "Daftar Akun" di layar Login. Register tampil sebagai halaman penuh di window yang sama (bukan dialog), memakai transisi curtain, dan akun baru otomatis berperan Kasir.
- **Error Inline Tanpa Popup:** Kesalahan login/register ditampilkan sebagai label merah di bawah field disertai animasi *shake*; tidak ada `JOptionPane` yang menghalangi alur.
- **Toggle Lihat Password:** Ikon mata (`EYE`/`EYE_OFF`) pada field password Login dan Register.
- **Dialog Profil Pengguna (`ProfilSaya`):** Pengguna yang sedang login dapat memperbarui nama lengkap dan mengubah kata sandi mereka secara langsung dari bilah atas aplikasi.
- **Manajemen Sesi Terisolasi (`Sesi.java`):** Menyimpan identitas pengguna aktif di memori aplikasi dan membersihkannya secara menyeluruh saat tombol Logout ditekan; helper peran: `isAdmin`, `isPimpinan`, `bisaLihatSemuaLaporan`, `bisaMengajukanTtd`, `bisaMenyetujuiTtd`.

---

### 12. 🚀 Splash Startup Bertahap (`SplashScreen`)

- **Jendela Pembuka Neobrutalism 900×560:** Logo toko ukuran besar di kartu cream, wordmark **CV. Almira Jaya Abadi**, ticker teal berjalan, dan lima blok progress.
- **Shape Drift & Curtain Exit:** Bentuk geometris (bintang/plus/lingkaran/kotak) bergerak halus; setelah siap, splash keluar dengan *curtain wipe* ke atas dan langsung menampilkan Login.
- **Tahap Berurutan:** Menyiapkan tampilan → Menghubungkan database → Memuat data master → Menyiapkan ikon → Siap.
- **Gagal Database Terlihat Jelas:** Bila MySQL tidak terhubung, splash menampilkan pesan merah + tombol Tutup (tidak hang tanpa kabar, tanpa retry otomatis).

---

## 👥 5. Role & Hak Akses (RBAC Matrix)

Sistem membagi pengguna menjadi tiga tingkat wewenang (*Role-Based Access Control*): **Admin**, **Kasir**, dan **Pimpinan**.

| Modul & Fungsionalitas | Admin | Kasir | Pimpinan | Keterangan Batasan Akses |
|---|:---:|:---:|:---:|---|
| **Dashboard** | ✅ (umum) | ✅ (umum) | ✅ (khusus Pimpinan) | Pimpinan langsung diarahkan ke `FormDashboardPimpinan` |
| **Master Buku / Kategori / Penerbit / Supplier / ATK** | ✅ | ❌ | ❌ | Menu disembunyikan dari sidebar Kasir & Pimpinan |
| **Manajemen User / Staf** | ✅ | ❌ | ❌ | Hanya Admin yang dapat mengelola akun |
| **Transaksi Penjualan (POS)** | ✅ | ✅ | ❌ | Kasir & Admin dapat melayani kasir |
| **Cetak Struk Belanja** | ✅ | ✅ | ❌ | Bebas dicetak/preview di kedua peran operasional |
| **Transaksi Pembelian / Restock + Faktur Formal** | ✅ | ❌ | ❌ | Kasir dilarang menginput faktur pembelian |
| **Transaksi Retur Buku** | ✅ | ✅ | ❌ | Kasir dapat melayani retur pembeli |
| **Riwayat Nota Penjualan** | ✅ (Semua) | ✅ (Milik Sendiri) | ❌ | Kasir hanya dapat melihat riwayat nota miliknya |
| **7 Jenis Laporan (lihat & export)** | ✅ (Semua) | ⚠️ (Penjualan & Retur saja) | ✅ (Semua) | Kasir hanya membuka Penjualan (transaksinya) dan Retur |
| **Ajukan Tanda Tangan Laporan** | ✅ | ❌ | ❌ | Satu-satunya jalur pengajuan; mewakili Kasir |
| **Setujui Tanda Tangan Laporan** | ❌ | ❌ | ✅ | Hanya lewat pengajuan Admin; tidak ada TTD langsung |
| **Lonceng Notifikasi Pengajuan** | ❌ | ❌ | ✅ | Menghitung pengajuan berstatus `MENUNGGU` |
| **Tab Menunggu / Arsip TTD** | ✅ | ❌ | ❌ (diganti tab Persetujuan/Riwayat) | Tab berbeda per role di Form Laporan yang sama |
| **Ubah Profil & Ganti Password** | ✅ | ✅ | ✅ | Dapat diakses melalui Top Bar |

---

## 🏗️ 6. Arsitektur & Tech Stack

Aplikasi dirancang menggunakan pola arsitektur berlapis **MVC (Model-View-Controller) + DAO (Data Access Object)**, ditambah lapisan arsip filesystem untuk tanda tangan:

```mermaid
flowchart TD
    subgraph UI_Layer ["🖥️ View Layer (Java Swing FlatLaf)"]
        Login[Login & Register]
        Menu[MenuUtama & TopBar + Lonceng]
        Forms[Form Master / Transaksi / Riwayat / Laporan]
        DashP[FormDashboardPimpinan]
        Dialogs[StrukDialog / ProfilSaya / PendingTtdDialog]
        TtdUI[TandaTanganDialog & SignaturePad]
    end

    subgraph Business_Layer ["⚙️ Logic & Security Layer"]
        Sesi[Sesi + helper peran TTD]
        Validasi[Validasi Field]
        Hash[HashUtil SHA-256]
        NotaGen[NotaGenerator NJ/FB/RT]
        ReportH[ReportHelper JasperReports]
        PendingH[PendingTtdHelper]
        Excel[ExcelExporter]
    end

    subgraph Data_Layer ["📦 DAO Layer (JDBC)"]
        DAO_Buku[BukuDAO / Impl]
        DAO_Penjualan[PenjualanDAO / Impl]
        DAO_Pembelian[PembelianDAO / Impl]
        DAO_User[UserDAO / Impl]
        DAO_Lain[Kategori / Penerbit / Supplier / Retur]
        TtdStore[RiwayatTtdStore - sidecar properties]
    end

    subgraph Persistence ["🗄️ Persistence Layer"]
        Koneksi[Koneksi.java Singleton]
        MySQL[(MySQL / MariaDB db_toko_buku)]
        Arsip[(Filesystem arsip/laporan/YYYY/MM)]
    end

    UI_Layer --> Business_Layer
    Business_Layer --> Data_Layer
    UI_Layer --> Data_Layer
    Data_Layer --> Koneksi
    ReportH --> Koneksi
    Koneksi --> MySQL
    TtdStore --> Arsip
    TtdUI --> TtdStore
    PendingH --> TtdStore
    ReportH --> TtdStore
```

### Rincian Dependensi & Pustaka:

| Komponen | Pustaka / Teknologi | Versi | Peran dalam Proyek |
|---|---|:---:|---|
| **Bahasa Pemrograman** | Java Development Kit (JDK) | 11+ | Runtime inti aplikasi (target compile Java 11) |
| **UI Look and Feel** | FormDev FlatLaf + Extras | 3.4 | Framework styling Neobrutalism |
| **Ikon Antarmuka** | Kordamp Ikonli MaterialDesign2 | 12.3.1 | Ikon vektor tajam resolusi tinggi |
| **Database Driver** | MySQL Connector/J | 8.4.0 | Jembatan komunikasi JDBC MySQL 8 |
| **Mesin Laporan** | JasperReports Core | 6.21.3 | Kompilasi & render dokumen laporan/PDF (7 template laporan + faktur pembelian) |
| **Mesin Excel** | Apache POI (poi-ooxml) | 5.2.5 | Export laporan ke `.xlsx` |
| **Visualisasi** | JFreeChart | 1.0.19 | Grafik batang tren omzet & buku terlaris |
| **Date Picker** | LGoodDatePicker | 11.2.1 | Komponen pemilih tanggal intuitif |
| **Pengujian** | JUnit Jupiter (JUnit 5) | 5.10.2 | Unit test (87 test pada 15 berkas test) |
| **Build & Packaging** | Apache Maven + Shade Plugin | 3.5.1 | Standar kompilasi & pembuatan Fat JAR |

> **Catatan penting:** fitur tanda tangan dua tahap **tidak menambah dependensi baru** dan **tidak mengubah skema database** — status pengajuan disimpan di sidecar `.properties` pada filesystem (Bagian 4.10.6).

---

## 📁 7. Struktur Direktori Proyek

```text
E:\Sistem-Informasi-Manajemen-Toko-Buku\
├── 📂 database/                    # Skrip skema, migrasi, dan seed data
│   ├── 📄 db_toko_buku.sql         # Dump lengkap phpMyAdmin (skema + data siap pakai)
│   ├── 📄 schema.sql               # Skema DDL murni (10 tabel database, termasuk akun pimpinan)
│   ├── 📄 seed_demo.sql            # Data demo kecil (buku, transaksi, akun SHA-256)
│   ├── 📄 seed_almira_real.sql     # Dataset realistis 80 produk + transaksi Sep–Nov 2026 (3 akun)
│   ├── 📄 verify_seed_almira.sql   # Query verifikasi konsistensi dataset realistis
│   ├── 📄 migrasi_ronde3.sql       # Kolom fitur POS lanjutan
│   ├── 📄 migrasi_ronde4.sql / migrasi_ronde4_buku_retur.sql  # Penyesuaian ATK & retur buku
│   └── 📄 migrasi_ronde5_pimpinan.sql # Tambah akun/role Pimpinan pada database lama
├── 📂 docs/                        # Dokumentasi teknis & spesifikasi produk
│   ├── 📄 prd.md                   # Product Requirements Document (PRD): fase, ERD, class & flow diagram
│   ├── 📄 DESIGN.md                # Panduan desain visual Neobrutalism
│   └── 📂 superpowers/             # Spec & plan per ronde pengembangan (lihat Bagian 14)
│       ├── 📂 specs/               # Dokumen desain per fitur/ronde
│       └── 📂 plans/               # Rencana implementasi per fitur/ronde
├── 📂 src/main/java/               # Source code utama aplikasi Java
│   ├── 📂 dao/                     # Antarmuka DAO dan implementasi JDBC
│   │   ├── BukuDAO.java / BukuDAOImpl.java
│   │   ├── PenjualanDAO.java / PenjualanDAOImpl.java
│   │   ├── PembelianDAO.java / PembelianDAOImpl.java
│   │   ├── UserDAO.java / UserDAOImpl.java
│   │   └── ... (Kategori, Penerbit, Supplier, Retur)
│   ├── 📂 koneksi/                 # Pengelola koneksi database JDBC
│   │   └── Koneksi.java            # Singleton Connection pool & URL database
│   ├── 📂 model/                   # POJO, DTO laporan, dan model TTD
│   │   ├── Buku.java, User.java, Penjualan.java, DetailPenjualan.java, ...
│   │   ├── LapGrafik.java, LapPenjualan.java, LapPendapatan.java, LapLabaKotor.java, LapPembelian.java, LapSupplier.java, LapRetur.java, LapStok.java, LapTerlaris.java, ...
│   │   ├── RiwayatTtd.java         # Status MENUNGGU/DISETUJUI/DIGANTIKAN + field Admin
│   │   └── PendingTtd.java         # DTO pengajuan menunggu untuk notifikasi/dashboard Pimpinan
│   ├── 📂 report/                  # Helper pelaporan JasperReports
│   │   └── ReportHelper.java       # Compile, fill (termasuk default parameter TTD), preview & export PDF
│   ├── 📂 util/                    # Utilitas, keamanan, tema, arsip TTD, dan konfigurasi
│   │   ├── AppConfig.java          # Parameter global (nama toko, batas diskon)
│   │   ├── HashUtil.java           # Enkripsi SHA-256 hashing
│   │   ├── Sesi.java               # Sesi pengguna aktif + helper peran (bisaMengajukanTtd/bisaMenyetujuiTtd)
│   │   ├── NotaGenerator.java      # Generator nomor dokumen transaksi otomatis
│   │   ├── RiwayatTtdStore.java    # Baca/tulis arsip PDF + sidecar + PNG Admin/Pimpinan
│   │   ├── PendingTtdHelper.java   # Daftar pengajuan MENUNGGU untuk lonceng & dashboard Pimpinan
│   │   ├── PeriodeData.java        # Periode bulan data terakhir (dashboard Pimpinan & notifikasi lama)
│   │   ├── ExcelExporter.java      # Export tabel ke .xlsx (Apache POI)
│   │   ├── NeoBrutalTheme.java     # Definisi warna, font, & styling Neobrutalism
│   │   ├── NeoShadowBorder.java    # Custom border bayangan tebal solid
│   │   ├── NeoChartStyle.java      # Styling chart: axis hitam, bar flat, hard shadow
│   │   ├── Motion.java             # Timer + easing untuk animasi Swing
│   │   └── Validasi.java           # Utilitas validasi input pengguna
│   └── 📂 view/                    # Komponen Antarmuka Grafis (Swing Forms)
│       ├── Login.java              # Router Login/Register (CardLayout + curtain)
│       ├── LoginPage.java          # Halaman form login split-screen
│       ├── RegisterPage.java       # Halaman penuh pendaftaran akun Kasir
│       ├── AuthScaffold.java       # Kerangka panel brand + form + ticker auth
│       ├── SplashScreen.java       # Jendela splash + tahap inisialisasi + curtain exit
│       ├── SplashBrandPanel.java   # Panel logo + shape drift splash
│       ├── MenuUtama.java          # Frame utama (sidebar maroon + top bar + lonceng Pimpinan + content switcher)
│       ├── SidebarButton.java      # Tombol menu sidebar dengan state aktif teal
│       ├── MotionPanel.java        # Panel fade/slide untuk transisi modul
│       ├── NeoPageHeader.java      # Header halaman: kicker mono + judul display + subtitle
│       ├── NeoFormStyle.java       # Skin shared field, combo, card, label, dan tombol
│       ├── NeoTableStyle.java      # Skin shared tabel + scrollpane
│       ├── NeoButton.java          # Tombol hard shadow + press feedback
│       ├── ProfilSaya.java         # Dialog ubah profil dan password pengguna
│       ├── FormDashboard.java      # Dashboard umum: hero omzet + KPI + 2 chart + tabel stok
│       ├── FormDashboardPimpinan.java # Dashboard Pimpinan: KPI, grafik, chips status, panel menunggu & terbaru
│       ├── FormPenjualan.java      # Halaman Point of Sale (POS) kasir
│       ├── StrukDialog.java        # Pratinjau dan pencetakan struk belanja kasir
│       ├── StrukReturDialog.java   # Bukti retur bertema neobrutalism
│       ├── FakturPembelianDialog.java      # Pratinjau faktur pembelian
│       ├── FakturPembelianFormalDialog.java # Faktur formal JasperReports (`faktur_pembelian.jrxml`)
│       ├── FormPembelian.java      # Halaman pengadaan barang dari supplier (+ riwayat faktur)
│       ├── FormRetur.java          # Halaman retur buku bermasalah
│       ├── FormRiwayat.java        # Halaman audit dan riwayat nota transaksi
│       ├── FormLaporan.java        # Halaman filter, preview 7 laporan, tab & banner TTD, export PDF/Excel
│       ├── TandaTanganDialog.java  # Dialog gambar TTD (mode Admin “Ajukan” / Pimpinan “Tandatangani”)
│       ├── SignaturePad.java       # Kanvas coretan mouse (warna, ketebalan, undo, export PNG)
│       ├── PendingTtdDialog.java   # Dialog daftar pengajuan MENUNGGU dari lonceng Pimpinan
│       └── FormBuku, FormKategori, FormPenerbit, FormSupplier, FormAtk, FormUser
├── 📂 src/test/java/               # Unit test JUnit 5 (15 berkas, 87 test)
│   ├── 📂 report/                  # ReportCompilationTest: kompilasi template + parameter TTD dua tahap
│   ├── 📂 util/                    # RiwayatTtdStoreTest, PendingTtdHelperTest, SesiRoleTest, PeriodeDataTest, MotionTest, NeoChartStyleTest
│   └── 📂 view/                    # SignaturePadTest, TandaTanganDialogTest, dialog & komponen UI lainnya
├── 📂 src/main/resources/          # Aset non-kode aplikasi
│   ├── 📂 images/                  # Aset grafis
│   │   ├── logo_ajb_transparent.png # Logo toko (dipakai apa adanya di splash/auth)
│   │   └── login_bg.jpg            # Latar halaman login
│   └── 📂 reports/                 # Desain template laporan JasperReports
│       ├── lap_data_buku.jrxml     # Data Master Barang (+ blok TTD Admin/Pimpinan)
│       ├── lap_penjualan.jrxml     # Laporan Penjualan (+ blok TTD)
│       ├── lap_pembelian.jrxml     # Laporan Pembelian (+ blok TTD)
│       ├── lap_pendapatan.jrxml    # Laporan Pendapatan (+ blok TTD)
│       ├── lap_laba_kotor.jrxml    # Laporan Laba Kotor/Margin (+ blok TTD)
│       ├── lap_supplier.jrxml      # Laporan Pengadaan Supplier (+ blok TTD)
│       ├── lap_retur.jrxml         # Laporan Retur Penjualan (+ blok TTD)
│       └── faktur_pembelian.jrxml  # Faktur pembelian formal (tanpa blok TTD)
├── 📂 arsip/                       # HASIL RUNTIME (gitignored): arsip/laporan/YYYY/MM berisi PDF + sidecar + PNG TTD
├── 📂 target/                      # Output hasil kompilasi Maven (gitignored)
│   └── 📦 sistem-toko-buku-1.0.0.jar # Standalone Shaded/Fat JAR siap eksekusi
├── 📄 pom.xml                      # Konfigurasi dependensi Maven & Shade plugin
├── 📄 TESTING.md                   # Catatan pengujian manual E2E aplikasi
└── 📄 README.md                    # Dokumentasi lengkap panduan proyek (file ini)
```

---

## 💻 8. Prasyarat Sistem (Prerequisites)

Sebelum menginstal dan menjalankan aplikasi, pastikan perangkat Anda telah memenuhi prasyarat berikut:

1. **Sistem Operasi:** Windows 10/11, macOS, atau Linux (64-bit).
2. **Java Development Kit (JDK):** Versi **11 atau lebih baru** (JDK 17, JDK 21, atau JDK 25 didukung penuh).
   - Periksa ketersediaan Java di terminal:
     ```powershell
     java -version
     ```
3. **Database Server:** **MySQL 8.x** atau **MariaDB 10.4+** (sangat disarankan menggunakan paket bundle **XAMPP**).
4. **Build Tool (Opsional untuk compile ulang):** **Apache Maven 3.6+** (atau gunakan fitur Maven bawaan dari IDE seperti NetBeans/IntelliJ).
5. **IDE Pilihan:** **Apache NetBeans (Disarankan)**, IntelliJ IDEA, Eclipse, atau Visual Studio Code.

---

## 🛠️ 9. Panduan Instalasi & Setup Database

Ikuti langkah-langkah berikut secara berurutan untuk memasang database dan menghubungkannya dengan aplikasi:

### Langkah 1: Nyalakan Service MySQL di XAMPP
1. Buka aplikasi **XAMPP Control Panel**.
2. Pada modul **MySQL**, klik tombol **Start** hingga indikator berubah menjadi warna hijau dan port `3306` aktif.
3. *(Opsional)* Nyalakan juga modul **Apache** jika Anda ingin mengelola database lewat antarmuka web phpMyAdmin.

---

### Langkah 2: Import Database ke MySQL

Anda dapat memilih salah satu dari **dua cara** berikut:

#### ⚡ Cara A: Lewat Terminal / Command Prompt (Sangat Cepat & Direkomendasikan)
Buka terminal (PowerShell atau Command Prompt) di folder proyek:

```powershell
# 1. Buat database baru bernama db_toko_buku
mysql -u root -e "CREATE DATABASE IF NOT EXISTS db_toko_buku;"

# 2. Import dump database lengkap (skema 10 tabel + data demo siap pakai)
mysql -u root db_toko_buku < database/db_toko_buku.sql
```

> [!TIP]
> Untuk data demo yang lebih realistis (80 produk, 785 penjualan, 36 pembelian,
> 20 retur, periode 15 Sep–11 Nov 2026), gunakan:
> ```powershell
> mysql -u root db_toko_buku < database/seed_almira_real.sql
> mysql -u root db_toko_buku < database/verify_seed_almira.sql
> ```
> Seed ini mereset seluruh tabel master + transaksi, lalu membuat ulang akun
> `admin`, `kasir`, dan `pimpinan` dengan password ter-hash SHA-256.

> [!TIP]
> Jika perintah di atas menampilkan pesan error `mysql is not recognized`, Anda dapat menggunakan path absolut MySQL dari XAMPP, contoh:
> `C:\xampp\mysql\bin\mysql.exe -u root -e "CREATE DATABASE IF NOT EXISTS db_toko_buku;"`

---

#### 🌐 Cara B: Lewat phpMyAdmin (Antarmuka Web)
1. Buka browser Anda dan akses: `http://localhost/phpmyadmin`
2. Klik menu **Databases** (Basis Data) pada tab atas.
3. Pada kolom *Database name*, ketik: `db_toko_buku` lalu klik tombol **Create**.
4. Klik database `db_toko_buku` yang baru dibuat di bilah sebelah kiri.
5. Klik tab **Import** pada bagian atas layar.
6. Klik tombol **Choose File** (Pilih Berkas) dan arahkan ke file:
   `E:\Sistem-Informasi-Manajemen-Toko-Buku\database\db_toko_buku.sql`
7. Gulir ke bawah dan klik tombol **Import** / **Go**.
8. Pastikan pesan sukses muncul dan terdapat **10 tabel** yang terdaftar:
   `buku`, `detail_pembelian`, `detail_penjualan`, `kategori`, `pembelian`, `penerbit`, `penjualan`, `retur`, `supplier`, `users`.

---

### Penjelasan Berkas SQL di Folder `database/`:

- **`db_toko_buku.sql` (Pilihan Utama):** Dump utuh terbaru dari phpMyAdmin yang sudah mencakup skema 10 tabel, kolom penyesuaian terbaru (`metode_bayar`, `diskon`, `deskripsi`), serta data demo buku dan transaksi lengkap.
- **`schema.sql`:** Skema DDL murni 10 tabel tanpa data transaksi demo (hanya akun bawaan, termasuk `pimpinan`).
- **`seed_demo.sql`:** Kumpulan data simulasi kecil (12 varian buku lengkap, transaksi penjualan multi-metode, pembelian, dan retur) dengan kata sandi terenkripsi SHA-256.
- **`seed_almira_real.sql`:** Dataset realistis untuk demo KKP: 80 produk (56 buku + 24 ATK), 11 penerbit, 6 supplier, 785 penjualan, 36 pembelian, dan 20 retur periode 15 Sep–11 Nov 2026 (Senin–Sabtu). Mereset seluruh tabel sebelum mengisi ulang.
- **`verify_seed_almira.sql`:** Query verifikasi setelah import seed realistis (jumlah baris, rentang tanggal, total, stok, retur, foreign key).
- **`migrasi_ronde3.sql`:** Skrip penambahan kolom fitur POS lanjutan bagi yang telah memiliki database versi lama tanpa perlu menghapus (*drop*) data yang sudah ada.
- **`migrasi_ronde4.sql` & `migrasi_ronde4_buku_retur.sql`:** Penyesuaian skema ATK dan retur buku pada database versi lama.
- **`migrasi_ronde5_pimpinan.sql`:** Menambahkan akun `pimpinan` (role Pimpinan) pada database lama yang belum memilikinya — wajib dijalankan bila database dibuat dari dump sebelum role Pimpinan ada.

> [!NOTE]
> Fitur tanda tangan dua tahap **tidak membutuhkan migrasi SQL apa pun**: status pengajuan disimpan di sidecar `.properties` pada folder `arsip/laporan/` (dibuat otomatis saat aplikasi berjalan), bukan di tabel `laporan_ttd` atau kolom baru.

---

### Langkah 3: Konfigurasi Parameter Koneksi JDBC
Buka file koneksi di:
[`src/main/java/koneksi/Koneksi.java`](file:///E:/Sistem-Informasi-Manajemen-Toko-Buku/src/main/java/koneksi/Koneksi.java)

Konfigurasi default bawaan telah disesuaikan dengan instalasi standar XAMPP:
```java
private static final String URL = "jdbc:mysql://localhost:3306/db_toko_buku?serverTimezone=Asia/Jakarta";
private static final String USER = "root";
private static final String PASS = "";
```

> [!NOTE]
> Jika server MySQL Anda menggunakan kata sandi kustom atau berjalan pada port selain `3306`, sesuaikan nilai konstanta `URL`, `USER`, atau `PASS` di file `Koneksi.java` tersebut.

---

## 🚀 10. Cara Menjalankan Aplikasi

Pilih salah satu metode berikut yang paling sesuai dengan lingkungan pengembangan Anda:

### 🌟 Opsi 1: Menjalankan Langsung Fat JAR Standalone (Instan Tanpa IDE)
Proyek ini sudah dilengkapi dengan file **Standalone Fat JAR** yang membungkus semua pustaka pendukung (termasuk engine JasperReports dan font ikon). Anda dapat langsung menjalankannya lewat Command Prompt / PowerShell:

```powershell
# Pastikan Anda berada di root direktori proyek:
java -jar target/sistem-toko-buku-1.0.0.jar
```

Aplikasi jendela Login berestetika Neobrutalism akan langsung terbuka di layar Anda!

> [!TIP]
> Jalankan aplikasi dari **root folder proyek** supaya folder arsip tanda tangan dibuat di `arsip/laporan/` pada repo. Untuk pengujian terisolasi, jalankan dengan direktori kerja lain, misalnya:
> `java -Duser.dir=C:\path\folder-kerja -jar target/sistem-toko-buku-1.0.0.jar`
> sehingga arsip pengujian tidak tercampur dengan arsip utama.

---

### ☕ Opsi 2: Menjalankan Menggunakan Apache NetBeans IDE
1. Jalankan **Apache NetBeans**.
2. Klik menu **File** $\rightarrow$ **Open Project...**
3. Arahkan ke folder `E:\Sistem-Informasi-Manajemen-Toko-Buku`. NetBeans akan otomatis mengenali proyek ini sebagai **Maven Project** (memiliki ikon huruf *m* kecil).
4. Klik kanan pada nama proyek di panel *Projects* $\rightarrow$ klik **Clean and Build**.
5. Tunggu hingga status bar di kanan bawah menampilkan tulisan **BUILD SUCCESS**.
6. Klik kanan pada proyek $\rightarrow$ pilih **Run** (atau tekan tombol `F6`). Main class `view.Login` akan otomatis dipanggil.

---

### 💻 Opsi 3: Menjalankan Menggunakan IntelliJ IDEA / VS Code
- **IntelliJ IDEA:**
  1. Pilih **File** $\rightarrow$ **Open** $\rightarrow$ pilih folder proyek.
  2. Buka jendela Maven tool window di sebelah kanan, klik icon **Reload All Maven Projects**.
  3. Buka file `src/main/java/view/Login.java`, klik ikon panah hijau **Run 'Login.main()'** pada editor.
- **Visual Studio Code:**
  1. Pasang *Extension Pack for Java*.
  2. Buka folder proyek. Tunggu Language Support for Java selesai memuat.
  3. Buka file `src/main/java/view/Login.java` dan klik tombol **Run** di atas method `main`.

---

### 🔨 Opsi 4: Build Ulang Menggunakan Maven CLI (Opsional)
Jika Anda melakukan modifikasi kode dan ingin memperbarui file JAR standalone:

```powershell
# Membersihkan dan membungkus ulang seluruh modul menjadi satu JAR
mvn clean package

# Jalankan hasil kompilasi baru
java -jar target/sistem-toko-buku-1.0.0.jar

# Jalankan seluruh unit test (87 test)
mvn test
```

---

## 🔑 11. Kredensial Akun Default

Setelah mengimpor database (`db_toko_buku.sql`, `seed_demo.sql`, `seed_almira_real.sql`, atau menjalankan `migrasi_ronde5_pimpinan.sql` pada database lama), Anda dapat masuk menggunakan akun berikut:

| Username | Password | Nama Lengkap | Peran (Role) | Akses Fitur Utama |
|---|---|---|---|---|
| **`admin`** | **`admin123`** | Administrator | **Admin** | Seluruh modul: Master Data, User, POS, Restock, Retur, 7 Laporan, **mengajukan TTD** (tab Menunggu Pimpinan & Arsip TTD) |
| **`kasir`** | **`kasir123`** | Kasir Demo | **Kasir** | Modul Kasir: POS Penjualan, Retur Pelanggan, Riwayat Transaksi Pribadi, Laporan Penjualan & Retur |
| **`pimpinan`** | **`pimpinan123`** | Pimpinan Toko | **Pimpinan** | Dashboard Pimpinan, lonceng notifikasi pengajuan, 7 Laporan, **menyetujui TTD** (tab Persetujuan TTD & Riwayat TTD) |

> [!IMPORTANT]
> **Catatan Keamanan Hashing:**
> Aplikasi memverifikasi kata sandi dengan fungsi hash `SHA-256`. Jika Anda memasukkan user baru secara manual via SQL, gunakan fungsi hash MySQL:
> ```sql
> INSERT INTO users (username, password, nama_lengkap, role)
> VALUES ('kasir2', SHA2('kasir123', 256), 'Kasir Shift 2', 'Kasir');
> ```
> Atau lebih mudah gunakan tombol **"DAFTAR AKUN"** pada layar login aplikasi yang otomatis mengenkripsi kata sandi secara aman (akun baru selalu berperan Kasir; role Admin/Pimpinan dibuat lewat Master User oleh Admin).

---

## 🧪 12. Alur Pengujian Cepat (Quick Testing Workflow)

### Unit Test Otomatis

Seluruh suite dapat dijalankan sekali perintah (membutuhkan MySQL aktif untuk beberapa test DAO/UI):

```powershell
mvn test
# Hasil saat ini: Tests run: 87, Failures: 0, Errors: 0 — BUILD SUCCESS
```

Cakupan utamanya: kompilasi & pengisian 7 template laporan termasuk parameter TTD dua tahap (`ReportCompilationTest`), round-trip sidecar & status (`RiwayatTtdStoreTest`), pemetaan pengajuan menunggu (`PendingTtdHelperTest`), peran sesi (`SesiRoleTest`), kanvas/dialog tanda tangan (`SignaturePadTest`, `TandaTanganDialogTest`), serta komponen UI bersama.

---

### Skenario 1: Verifikasi Hak Akses & Operasional Kasir
1. Buka aplikasi, masuk dengan akun: `kasir` / `kasir123`.
2. **Periksa Sidebar:** Pastikan menu kategori *MASTER* (Buku, Kategori, Penerbit, Supplier, ATK, User), menu *Pembelian*, dan lonceng notifikasi tidak tampil.
3. **Buka Menu Penjualan (POS):**
   - Cari buku (misal: ketik `Senja` atau kode `BK-001`).
   - Isi kolom **Diskon (%)** dan/atau **Potongan (Rp)** $\rightarrow$ Amati total belanja terhitung otomatis.
   - Tambah buku ke keranjang $\rightarrow$ Coba masukkan kuantitas melebihi stok (sistem harus menolak dengan popup peringatan).
   - Pilih metode bayar: `Tunai`, masukkan nominal bayar $\ge$ total $\rightarrow$ Klik **Simpan Transaksi**.
   - Amati jendela **Struk Dialog** muncul menampilkan format nota 42 kolom. Coba klik tombol **Salin Struk** atau **Cetak Struk**.
4. **Buka Menu Riwayat:**
   - Transaksi nota yang baru saja Anda buat akan muncul di daftar. Klik ganda baris tersebut untuk mencetak ulang struknya.
   - Perhatikan bahwa kasir hanya melihat transaksi milik akunnya sendiri.
5. **Buka Menu Laporan:**
   - Pilihan jenis laporan terkunci otomatis hanya pada opsi *Penjualan* dan *Retur*.
   - Perhatikan Form Laporan hanya memiliki **2 tab** (Tabel Data Preview & Kurva & Grafik Visual) dan **tanpa banner/tab TTD** — perilaku Kasir memang tidak berubah oleh fitur TTD.
6. Klik **Logout** di bagian bawah sidebar untuk kembali ke jendela login.

---

### Skenario 2: Operasional Penuh Administrator (tanpa TTD)
1. Buka aplikasi, masuk dengan akun: `admin` / `admin123`.
2. **Dashboard Interaktif:** Perhatikan hero omzet maroon, KPI (transaksi, item terjual, stok menipis), dua chart neobrutalism, dan tabel stok menipis. Angka KPI dan grafik bertambah sesuai penjualan yang dilakukan kasir tadi.
3. **Master Data:** Buka menu **Buku**, coba tambah data judul buku baru, edit harganya, atau lakukan pencarian live.
4. **Pembelian / Restock:** Buka menu **Pembelian**, pilih supplier, pilih buku, tentukan jumlah stok yang dipasok, dan klik Simpan. Kembali ke master buku untuk memverifikasi stoknya telah bertambah.
5. **Retur Barang:** Buka menu **Retur**, ketik nomor nota penjualan kasir sebelumnya. Pilih buku yang ingin diretur, isi kuantitas dan alasan $\rightarrow$ Klik Simpan. Verifikasi stok buku di master bertambah kembali.
6. **Pelaporan Eksekutif:** Buka menu **Laporan**, pilih jenis laporan, tentukan rentang tanggal, lalu klik **Pratinjau PDF** (JasperViewer akan terbuka) atau klik **Export PDF/Excel** (pilih lokasi penyimpanan file).

---

### Skenario 3: Tanda Tangan Dua Tahap — Admin Mengajukan, Pimpinan Menyetujui ⭐

Gunakan periode satu hari yang datanya tidak kosong, misalnya **Penjualan 11 November 2026 s.d. 11 November 2026**.

**Tahap A — Admin mengajukan:**
1. Login `admin` / `admin123`, buka menu **Laporan**, jenis **Penjualan**, periode **11 Nov 2026 s.d. 11 Nov 2026** $\rightarrow$ **Terapkan**. Tabel menampilkan 13 baris.
2. Perhatikan banner: *“Belum diajukan ke Pimpinan”* dengan tombol **Ajukan TTD**. Form memiliki 4 tab (termasuk **Menunggu Pimpinan** dan **Arsip TTD**).
3. Klik **Ajukan TTD** $\rightarrow$ dialog *Ajukan Tanda Tangan* terbuka. Gambarkan coretan dengan mouse (atur warna/ketebalan bila perlu) $\rightarrow$ klik **Ajukan**. Bila kanvas kosong, sistem meminta konfirmasi — itu disengaja.
4. Dialog sukses *Pengajuan Terkirim* $\rightarrow$ klik **Tutup** (atau **Buka PDF** untuk melihat PDF pengajuan: blok kiri terisi gambar Admin, blok kanan bertuliskan kecil merah “MENUNGGU PERSETUJUAN PIMPINAN”).
5. Banner berubah menjadi *“Menunggu persetujuan Pimpinan — diajukan …”* dengan tombol **Ajukan Ulang**. Tab **Menunggu Pimpinan** berisi 1 baris; tab **Arsip TTD** masih kosong.
6. *(Opsional — Ajukan Ulang)* Dari banner/tab Menunggu, klik **Ajukan Ulang**, gambar ulang, klik **Ajukan**. Pengajuan lama otomatis menjadi `DIGANTIKAN` (tersembunyi); tab Menunggu tetap **1 baris** (pengajuan terbaru).
7. Verifikasi arsip di `arsip/laporan/<YYYY>/<MM>/` (jalankan aplikasi dari root repo): terdapat `.pdf`, `.properties` (`status=MENUNGGU`, `admin` terisi, `waktu_admin` terisi, `waktu` kosong, `file_ttd_admin_png` terisi), dan PNG `<nama>_admin.png`.

**Tahap B — Pimpinan memeriksa & menyetujui:**
8. Logout, login `pimpinan` / `pimpinan123`. Aplikasi langsung membuka **Dashboard Pimpinan**; panel *Menunggu Persetujuan* berisi 1 pengajuan, dan lonceng di bilah atas berbunyi **Notifikasi (1)**.
9. Klik lonceng $\rightarrow$ dialog *Pengajuan Menunggu Persetujuan* menampilkan 1 baris dengan kolom **Diajukan Oleh**. Tutup dialog.
10. Buka menu **Laporan**, jenis/periode yang sama. Banner pimpinan berbunyi *“Pengajuan Admin … menunggu persetujuan”*. Buka tab **Persetujuan TTD** (1 baris), klik barisnya $\rightarrow$ **Setujui & Tandatangani**.
11. Dialog *Periksa & Tandatangani* terbuka dengan data terbaru $\rightarrow$ gambar coretan $\rightarrow$ **Tandatangani** $\rightarrow$ dialog *Persetujuan Berhasil*.
12. Verifikasi: baris pindah dari tab Persetujuan ke **Riwayat TTD** (1 baris); banner menjadi *“Sudah disetujui pada …”* + **Buka PDF**; lonceng kembali **Notifikasi** tanpa angka. Buka PDF final: blok kiri “Diajukan oleh, Admin” dan blok kanan “Disetujui oleh, Pimpinan” sama-sama terisi gambar + nama + tanggal; **tidak ada** teks MENUNGGU. Path `file_pdf` pada sidecar **tidak berubah** (PDF yang sama yang ditimpa), kini `status=DISETUJUI`, `pimpinan`/`waktu`/`file_ttd_png` terisi.
13. Login kembali sebagai Admin pada laporan yang sama: banner *“Sudah disetujui Pimpinan …”*, tab Menunggu kosong, tab **Arsip TTD** berisi 1 baris.
14. *(Opsional — Data Master)* Ulangi untuk **Data Master Barang** dengan filter **Buku** lalu **ATK** secara terpisah (filter **Semua** hanya menampilkan status gabungan dan tombol TTD disembunyikan).

> [!TIP]
> Sebelum Tahap A, **Pratinjau PDF / Export PDF** pada laporan yang sama tetap menampilkan label lama (“Dibuat Oleh, / Kasir / Petugas Admin”) karena belum ada pengajuan — ini disengaja (`ReportHelper` memberi default parameter TTD kosong).

---

## ❓ 13. Solusi Kendala Umum (Troubleshooting & FAQ)

### 🔴 Kendala 1: `Communications link failure` / `Connection refused`
- **Penyebab:** Service MySQL di XAMPP belum aktif, atau port MySQL bukan `3306`.
- **Solusi:**
  1. Buka XAMPP Control Panel, pastikan modul MySQL sudah berstatus **Running** (warna hijau).
  2. Periksa port MySQL di XAMPP. Jika berjalan di port lain (misal `3307`), ubah konstanta `URL` pada `Koneksi.java` menjadi:
     `jdbc:mysql://localhost:3307/db_toko_buku?...`

---

### 🔴 Kendala 2: `Table 'db_toko_buku.users' doesn't exist`
- **Penyebab:** Database `db_toko_buku` belum dibuat atau file SQL belum diimpor.
- **Solusi:** Jalankan kembali langkah impor database dari terminal atau phpMyAdmin sesuai panduan di [Bagian 9](#️-9-panduan-instalasi--setup-database).

---

### 🔴 Kendala 3: Gagal Login padahal Username & Password Benar
- **Penyebab:** Anda hanya mengimpor `schema.sql` lama yang berisi password plain text, sementara aplikasi memvalidasi hash SHA-256.
- **Solusi:** Jalankan query perbaikan berikut di SQL tab phpMyAdmin atau terminal:
  ```sql
  UPDATE users SET password = SHA2('admin123', 256) WHERE username = 'admin';
  ```
  Atau import file `database/seed_demo.sql`, `database/seed_almira_real.sql`, atau `database/db_toko_buku.sql`.

---

### 🔴 Kendala 4: Akun Pimpinan Tidak Ada / Tidak Bisa Login sebagai Pimpinan
- **Penyebab:** Database dibuat dari dump lama sebelum role Pimpinan ditambahkan (Ronde 5).
- **Solusi:** Jalankan `database/migrasi_ronde5_pimpinan.sql`, atau import ulang `seed_almira_real.sql` / `db_toko_buku.sql` terbaru, lalu login dengan `pimpinan` / `pimpinan123`.

---

### 🔴 Kendala 5: Ekspor Laporan PDF Gagal atau Error JasperReports
- **Penyebab:** Folder tujuan ekspor tidak memiliki hak akses tulis (*write permissions*) atau pustaka dependency shade bentrok.
- **Solusi:**
  1. Pastikan Anda memilih folder penyimpanan yang memiliki hak akses penuh (misal: folder `Documents` atau `Desktop`).
  2. Gunakan file executable standalone yang telah dipaketkan di `target/sistem-toko-buku-1.0.0.jar` yang telah teruji 100% kompatibel mengekspor PDF di luar IDE.

---

### 🔴 Kendala 6: Persetujuan TTD Gagal (“Gagal menyetujui laporan…”) / PDF Sedang Dibuka
- **Penyebab:** File PDF pengajuan sedang dibuka viewer lain sehingga tidak bisa ditimpa saat persetujuan.
- **Solusi:** Tutup jendela viewer PDF tersebut, lalu ulangi **Setujui & Tandatangani**. Pengajuan tetap berstatus `MENUNGGU` (sidecar tidak berubah) sehingga aman diulang — tidak ada arsip ganda.
- Bila muncul dialog “Tanda tangan Admin tidak ditemukan”, gambar `<nama>_admin.png` terhapus/terpindah dari folder arsip; pilih **Yes** untuk tetap menyetujui tanpa gambar Admin, atau kembalikan file PNG-nya lalu coba lagi.

---

### 🔴 Kendala 7: Pengajuan Tidak Muncul di Banner/Tab (atau Tiba-Tiba Hilang)
- **Penyebab & solusi berurutan:**
  1. **Status `DIGANTIKAN` memang disembunyikan** — cek sidecar di `arsip/laporan/<YYYY>/<MM>/*.properties`; hanya pengajuan terbaru per kunci yang tampil.
  2. **Periode/filter harus persis sama** — kunci arsip dibentuk dari jenis + filter + tanggal dari/sampai. Laporan yang sama dengan tanggal berbeda adalah pengajuan berbeda.
  3. **Folder arsip mengikuti direktori kerja saat aplikasi dijalankan** (`user.dir`). Bila aplikasi dijalankan dari folder lain (atau dengan `-Duser.dir` berbeda), arsip akan dicari/dibuat di folder tersebut. Jalankan dari root repo agar konsisten di `arsip/laporan/`.
  4. **Data Master filter “Semua”** memang tidak pernah bisa diajukan — pilih filter **Buku** atau **ATK**.

---

## 📂 14. Dokumentasi Terkait

README ini adalah pintu masuk utama. Dokumentasi pendukung tersimpan di folder [`docs/`](docs/) dan berkas-berkas berikut:

| Dokumen | Isi |
|---|---|
| [`docs/prd.md`](docs/prd.md) | *Product Requirements Document*: ringkasan proyek, tech stack, setup database, struktur package, role & akses, fitur per form, fase pengerjaan & *Definition of Done*, serta diagram (ERD, class per modul, flow POS/login/pembelian/retur/laporan, use case per role, arsitektur layered) |
| [`docs/DESIGN.md`](docs/DESIGN.md) | Panduan desain visual Neobrutalism: prinsip, palet warna, tipografi, dasar FlatLaf, komponen shadow offset, ikon, ilustrasi & spesifikasi per layar, checklist konsistensi |
| [`docs/superpowers/specs/`](docs/superpowers/specs/) | Spesifikasi desain per ronde/fitur, misalnya `2026-11-10-seed-data-almira-design.md` (seed realistis) dan `2026-11-11-bagian-f-tampilan-layar-design.md` (penyusunan sub-bab tampilan layar KKP) |
| [`docs/superpowers/plans/`](docs/superpowers/plans/) | Rencana implementasi per ronde/fitur (ronde 3 POS & laporan, ronde 4 ATK, ronde 5 stabilisasi splash, ronde 6 redesign auth, seed Almira, bagian F tampilan layar, riwayat faktur pembelian, dsb.) — menjadi jejak *tips* keputusan tiap tahap pengembangan |
| [`TESTING.md`](TESTING.md) | Catatan pengujian manual E2E per skenario (akun & cara masuk, isi seed realistis, skenario Admin/Kasir, bug yang pernah diperbaiki, skenario UI auth/internal, batasan yang diketahui) |
| [`database/`](database/) | Skema, dump, seed demo/realistis, query verifikasi, dan migrasi per ronde (dirinci di Bagian 9) |

QR/artefak hasil pengujian (screenshot layar, render PDF final) untuk keperluan laporan KKP disimpan **di luar git** pada folder `laporan/` (gitignored, “generated”), termasuk sub-bab tampilan layar Bab 4 yang gambarnya diambil dari aplikasi yang sama.

---

## 👨‍💻 15. Tim Pengembang & Lisensi

Proyek ini dikembangkan sebagai karya **Kuliah Kerja Praktik (KKP) Sistem Informasi** untuk digitalisasi operasional retail buku:

- **Instansi Mitra:** Toko Buku CV. Almira Jaya Abadi
- **Arsitektur & Pengembangan:** Tim Mahasiswa Pengembang Sistem Informasi
- **Lisensi:** *Academic & Proprietary Use* untuk CV. Almira Jaya Abadi. Seluruh kode sumber terbuka untuk keperluan evaluasi akademik dan pembelajaran.

---

<div align="center">
  <b>⭐ Jangan lupa berikan bintang pada repositori ini jika bermanfaat! ⭐</b>
  <br>
  <i>Built with passion, coffee, and clean Java code.</i>
</div>
