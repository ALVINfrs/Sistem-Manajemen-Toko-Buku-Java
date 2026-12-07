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
- [🔬 6A. Diagram & Seluk-Beluk Kode (Detail Implementasi)](#-6a-diagram--seluk-beluk-kode-detail-implementasi)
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

## 🔬 6A. Diagram & Seluk-Beluk Kode (Detail Implementasi)

Bagian ini adalah peta lengkap kode sumber: skema database (ERD), diagram kelas per lapisan, diagram alur/alur kerja, algoritma per modul (rumus, validasi, query, dan pola transaksi), sampai peta navigasi “mau mengubah X, buka file Y”. Pembaca (termasuk agen AI) yang hanya membaca Bagian 6A ini seharusnya sudah bisa menelusuri seluruh perilaku aplikasi dari titik masuk sampai ke SQL dan file arsip.

### 6A.1 Entity Relationship Diagram (ERD) — 10 Tabel

Skema mengikuti `database/schema.sql` persis (10 tabel). Semua relasi transaksi memakai `FOREIGN KEY` eksplisit; tidak ada tabel untuk arsip tanda tangan (disimpan di filesystem, lihat Bagian 4.10.6).

```mermaid
erDiagram
    users ||--o{ penjualan : "membuat / tercatat sebagai kasir (id_user)"
    users ||--o{ pembelian : "mencatat (id_user)"
    kategori ||--o{ buku : "mengelompokkan (id_kategori)"
    penerbit ||--o{ buku : "menerbitkan (id_penerbit, nullable)"
    supplier ||--o{ pembelian : "menyediakan (id_supplier)"
    penjualan ||--|{ detail_penjualan : "berisi (id_penjualan)"
    buku ||--o{ detail_penjualan : "terjual (id_buku)"
    pembelian ||--|{ detail_pembelian : "berisi (id_pembelian)"
    buku ||--o{ detail_pembelian : "dibeli (id_buku)"
    penjualan ||--o{ retur : "diretur sebagian (id_penjualan)"
    buku ||--o{ retur : "dikembalikan (id_buku)"

    users {
        int id_user PK
        string username UK
        string password "hash SHA-256 hex"
        string nama_lengkap
        enum role "Admin|Kasir|Pimpinan"
        timestamp created_at
    }
    kategori {
        int id_kategori PK
        string nama_kategori
        string deskripsi
    }
    penerbit {
        int id_penerbit PK
        string nama_penerbit
        string alamat
        string no_telp
    }
    supplier {
        int id_supplier PK
        string nama_supplier
        string alamat
        string no_telp
    }
    buku {
        int id_buku PK
        string kode_buku UK
        string judul
        string penulis
        int id_penerbit FK
        int id_kategori FK
        decimal harga_beli
        decimal harga_jual
        int stok
        enum jenis "Buku|ATK"
        string satuan
        text deskripsi
        timestamp created_at
    }
    penjualan {
        int id_penjualan PK
        string no_nota UK "NJ-yyyyMMdd-NNNN"
        datetime tanggal
        int id_user FK
        decimal total "setelah diskon"
        decimal bayar
        decimal kembalian
        string metode_bayar "Tunai|Transfer|QRIS|..."
        decimal diskon "rupiah diskon tersimpan"
    }
    detail_penjualan {
        int id_detail PK
        int id_penjualan FK
        int id_buku FK
        int qty
        decimal harga_jual "snapshot harga saat transaksi"
        decimal subtotal "qty * harga_jual"
    }
    pembelian {
        int id_pembelian PK
        string no_faktur UK "FB-yyyyMMdd-NNNN"
        datetime tanggal
        int id_supplier FK
        int id_user FK
        decimal total
    }
    detail_pembelian {
        int id_detail PK
        int id_pembelian FK
        int id_buku FK
        int qty
        decimal harga_beli "snapshot harga beli faktur"
        decimal subtotal "qty * harga_beli"
    }
    retur {
        int id_retur PK
        string no_retur UK "RT-yyyyMMdd-NNNN"
        datetime tanggal
        int id_penjualan FK
        int id_buku FK
        int qty
        string alasan
    }
```

**Catatan isi ERD yang penting untuk dipahami sebelum membaca kode laporan:**

1. **Satu tabel `buku` untuk dua jenis barang.** Buku dan ATK adalah baris-baris dalam tabel `buku` yang sama, dibedakan kolom `jenis ENUM('Buku','ATK')` (+ kolom `satuan` untuk ATK, mis. pcs/pak/rim). Karena itu filter “Jenis Barang” di laporan hanyalah filter kolom ini.
2. **Harga disimpan dua kali dengan peran berbeda.** `detail_penjualan.harga_jual` adalah *snapshot* harga jual saat transaksi terjadi, sedangkan `buku.harga_beli` adalah harga beli *terkini* di master. Laporan Laba Kotor memakai keduanya sekaligus (lihat 6A.3) — konsekuensinya dibahas di sana.
3. **Tidak ada tabel `laporan_ttd`.** Status pengajuan tanda tangan hidup di sidecar `.properties` (Bagian 4.10.6); ERD sengaja tidak menampilkannya.
4. Semua query laporan memakai pola `WHERE DATE(tanggal) BETWEEN ? AND ?` (inklusif dua ujung, diindeks secara konseptual per hari) dan `PreparedStatement` (tidak ada string concatenation dari input pengguna).

---

### 6A.2 Class Diagram — Model Entitas & DTO Laporan

Semua kelas di paket `model` adalah POJO polos (field private + getter/setter, tanpa logika bisnis kecuali `RiwayatTtd` dan `PendingTtd.fromRiwayat`). DTO laporan (`Lap*`) dibuat oleh DAO dari hasil JOIN dan langsung dipakai `FormLaporan` untuk tabel/KPI/chart serta sebagai *bean* JasperReports (`JRBeanCollectionDataSource` membaca getter).

```mermaid
classDiagram
    class User {
        -int idUser
        -String username
        -String password "hash SHA-256"
        -String namaLengkap
        -String role
    }
    class Kategori {
        -int idKategori
        -String namaKategori
        -String deskripsi
    }
    class Penerbit {
        -int idPenerbit
        -String namaPenerbit
        -String alamat
        -String noTelp
    }
    class Supplier {
        -int idSupplier
        -String namaSupplier
        -String alamat
        -String noTelp
    }
    class Buku {
        -int idBuku
        -String kodeBuku
        -String judul
        -String penulis
        -Integer idPenerbit
        -Integer idKategori
        -String namaPenerbit "denormalisasi JOIN"
        -String namaKategori "denormalisasi JOIN"
        -double hargaBeli
        -double hargaJual
        -int stok
        -String jenis "Buku|ATK"
        -String satuan
        -String deskripsi
    }
    class Penjualan {
        -int idPenjualan
        -String noNota
        -LocalDateTime tanggal
        -int idUser
        -String username "denormalisasi JOIN"
        -double total
        -double bayar
        -double kembalian
        -String metodeBayar
        -double diskon
    }
    class DetailPenjualan {
        -int idDetail
        -int idPenjualan
        -int idBuku
        -String kodeBuku
        -String judul
        -int qty
        -double hargaJual
        -double subtotal
    }
    class Pembelian {
        -int idPembelian
        -String noFaktur
        -LocalDateTime tanggal
        -int idSupplier
        -String namaSupplier "denormalisasi JOIN"
        -int idUser
        -String username "denormalisasi JOIN"
        -double total
    }
    class DetailPembelian {
        -int idDetail
        -int idPembelian
        -int idBuku
        -String kodeBuku
        -String judul
        -int qty
        -double hargaBeli
        -double subtotal
    }
    class Retur {
        -int idRetur
        -String noRetur
        -LocalDateTime tanggal
        -int idPenjualan
        -String noNota "denormalisasi JOIN"
        -int idBuku
        -String kodeBuku
        -String judul
        -int qty
        -String alasan
        -double hargaJual
    }
    class LapPenjualan {
        -String noNota
        -LocalDateTime tanggal
        -String kasir
        -double total
        -String metodeBayar
        -double diskon
    }
    class LapPendapatan {
        -String noNota
        -LocalDateTime tanggal
        -String judul
        -int qty
        -double hargaBeli
        -double hargaJual
        -double laba
        -String jenis
    }
    class LapLabaKotor {
        -String noNota
        -LocalDateTime tanggal
        -String kodeBuku
        -String judul
        -int qty
        -double hargaBeli
        -double hargaJual
        -double totalModal
        -double totalOmset
        -double labaKotor
        -double marginPct
        -String jenis
    }
    class LapPembelian {
        -String noFaktur
        -LocalDateTime tanggal
        -String supplier
        -String kasir
        -double total
    }
    class LapSupplier {
        -int idSupplier
        -String namaSupplier
        -String noTelp
        -String alamat
        -int totalFaktur
        -int totalPcs
        -double totalBiaya
    }
    class LapRetur {
        -String noRetur
        -LocalDateTime tanggal
        -String noNota
        -String kodeBuku
        -String judul
        -int qty
        -double hargaJual
        -double totalRefund
        -String alasan
    }
    class LapStok {
        -String kodeBuku
        -String judul
        -String kategori
        -String penerbit
        -double hargaBeli
        -double hargaJual
        -int stok
        -String jenis
    }
    class LapGrafik {
        -String label
        -double nilai
    }
    class LapTerlaris {
        -String kodeBuku
        -String judul
        -int totalQty
        -double totalOmzet
    }
    class RiwayatTtd {
        -String kunci
        -String jenis
        -String filter
        -LocalDate periodeDari
        -LocalDate periodeSampai
        -int jumlahData
        -double totalFinansial
        -String pimpinan
        -LocalDateTime waktu
        -String filePdf
        -String fileTtdPng
        -String status "MENUNGGU|DISETUJUI|DIGANTIKAN"
        -String admin
        -LocalDateTime waktuAdmin
        -String fileTtdAdminPng
        +String getStatusEfektif()
        +LocalDateTime getWaktuArsip()
    }
    class PendingTtd {
        -String jenis
        -String filter
        -LocalDate periodeDari
        -LocalDate periodeSampai
        -int jumlahData
        -double totalFinansial
        -String kunci
        -String admin
        -LocalDateTime waktuPengajuan
        -String filePdf
        +PendingTtd fromRiwayat(RiwayatTtd)
    }

    Penjualan "1" --> "*" DetailPenjualan : berisi
    Pembelian "1" --> "*" DetailPembelian : berisi
    Buku "*" --> "*" DetailPenjualan : diacu via idBuku
    Buku "*" --> "*" DetailPembelian : diacu via idBuku
    Penjualan "1" --> "*" Retur : sebagian diretur
    RiwayatTtd ..> PendingTtd : fromRiwayat()
```

**Cara membaca relasi model ini:**

- Entitas transaksional berpasangan header–detail (`Penjualan`–`DetailPenjualan`, `Pembelian`–`DetailPembelian`): header disimpan lebih dulu, id hasil *generated keys* menjadi FK semua detail dalam satu transaksi (lihat algoritma di 6A.6).
- Field “denormalisasi JOIN” (mis. `Buku.namaPenerbit`, `Penjualan.username`, `Retur.noNota`) diisi DAO dari JOIN agar form tidak perlu query tambahan per baris.
- DTO `Lap*` tidak punya relasi antar-sesama; semuanya adalah *proyeksi baca* dari JOIN + hitungan SQL/Java (lihat 6A.3 untuk Laba Kotor dan 6A.7 untuk laporan lain).

---

### 6A.3 Class Diagram Khusus — Laporan Laba Kotor / Margin

Diagram ini sesuai permintaan eksplisit: kelas inti laporan laba ditampilkan terpisah, lengkap dengan metode DAO, titik integrasi `FormLaporan`, dan variabel ringkasan template JasperReports-nya.

```mermaid
classDiagram
    class LapLabaKotor {
        -String noNota
        -LocalDateTime tanggal
        -String kodeBuku
        -String judul
        -int qty
        -double hargaBeli
        -double hargaJual
        -double totalModal
        -double totalOmset
        -double labaKotor
        -double marginPct
        -String jenis
        +LapLabaKotor(noNota, tanggal, kodeBuku, judul, qty, hargaBeli, hargaJual, totalModal, totalOmset, labaKotor, marginPct)
        +getMarginPct() double
    }
    class PenjualanDAO {
        <<interface>>
        +List~LapLabaKotor~ lapLabaKotor(LocalDate a, LocalDate b)
        +List~LapPendapatan~ lapPendapatan(LocalDate a, LocalDate b)
        +List~LapPenjualan~ lapPenjualan(LocalDate a, LocalDate b)
    }
    class PenjualanDAOImpl {
        -Connection c
        +List~LapLabaKotor~ lapLabaKotor(LocalDate a, LocalDate b)
        +int saveWithDetail(Penjualan h, List~DetailPenjualan~ d)
    }
    class FormLaporan {
        -List~Object~ currentRawData
        -double totalFinansialSaatIni
        +buildData() List
        +terapkanFilterJenis(List, String) List
        +updateKpiMetrics()
        +updateChartVisual()
        +jrxmlPath() String
    }
    class LapLabaKotorJrxml {
        <<jasper template>>
        -field noNota
        -field tanggal
        -field kodeBuku
        -field judul
        -field qty
        -field hargaBeli
        -field hargaJual
        -field totalModal
        -field totalOmset
        -field labaKotor
        -variable SUM_OMSET calculation=Sum
        -variable SUM_MODAL calculation=Sum
        -variable SUM_LABA calculation=Sum
    }

    PenjualanDAOImpl ..|> PenjualanDAO : implements
    PenjualanDAOImpl ..> LapLabaKotor : membuat per baris JOIN
    FormLaporan --> PenjualanDAO : memanggil buildData()
    FormLaporan ..> LapLabaKotor : filter jenis in-memory
    LapLabaKotorJrxml ..> LapLabaKotor : $F{...} bean fields
    FormLaporan ..> LapLabaKotorJrxml : jrxmlPath() = /reports/lap_laba_kotor.jrxml
```

#### Algoritma Laporan Laba Kotor (langkah demi langkah)

1. **Pemicu di form:** pengguna memilih Jenis = *Laba Kotor / Margin*, filter Jenis Barang (Semua/Buku/ATK), lalu **Terapkan**. `FormLaporan.buildData()` memanggil `penjualanDAO.lapLabaKotor(dari, sampai)`.
2. **Query SQL** (`PenjualanDAOImpl.lapLabaKotor`) — satu JOIN tiga tabel per baris item terjual:

   ```sql
   SELECT p.no_nota, p.tanggal, b.kode_buku, b.judul, b.jenis, dp.qty,
          b.harga_beli, dp.harga_jual,
          (dp.qty * b.harga_beli)                       AS total_modal,
          (dp.qty * dp.harga_jual)                      AS total_omset,
          ((dp.qty * dp.harga_jual)
             - (dp.qty * b.harga_beli))                 AS laba_kotor
   FROM detail_penjualan dp
   JOIN penjualan p ON dp.id_penjualan = p.id_penjualan
   JOIN buku       b ON dp.id_buku      = b.id_buku
   WHERE DATE(p.tanggal) BETWEEN ? AND ?
   ORDER BY p.tanggal DESC, p.id_penjualan DESC;
   ```

   - `b.harga_beli`: harga beli **terkini** dari master `buku`.
   - `dp.harga_jual`: harga jual **snapshot** saat transaksi (`detail_penjualan`), bukan harga jual terkini.
   - Urutan hasil *menurun* (terbaru dulu) — berbeda dari `lapPendapatan` yang menaik.
3. **Hitungan di Java per baris:** `margin = omset > 0 ? (laba / omset) * 100.0 : 0.0` (persen, guard bagi-nol), lalu DTO dibuat dan `setJenis(...)` diisi dari kolom `b.jenis`. Jadi `LapLabaKotor` adalah DTO pasif: matematika margin terjadi di DAO, bukan di getter.
4. **Filter Jenis Barang bukan di SQL.** `FormLaporan.terapkanFilterJenis(list, filter)` menyaring daftar di memori: filter `"Semua"`/null meloloskan semua; selain itu hanya baris yang `jenis`-nya sama persis yang lolos, dan `jenis == null` diperlakukan sebagai `"Buku"` (kompatibilitas data lama). Inilah alasan filter Buku/ATK pada laporan ini *tidak* mengubah kunci/parameter query laporan di DAO.
5. **KPI (kartu di atas tabel)** dihitung dari daftar yang sudah terfilter (`updateKpiMetrics`, kasus Laba Kotor):
   - Total Data = jumlah baris item.
   - Total Volume = $\sum qty$.
   - Total Finansial = $\sum labaKotor$ (disimpan juga ke `totalFinansialSaatIni` yang dipakai ringkasan dialog TTD).
   - Rasio/Margin = $\dfrac{\sum labaKotor}{\sum omset} \times 100\%$ (0% bila omset 0), format satu desimal.
6. **Grafik Kurva & Grafik Visual:** laba per hari di-agregasi di memori — kunci `dd/MM` dari `tanggal`, nilai = jumlah `labaKotor` hari itu dibagi 1000 (ribuan rupiah), digambar sebagai grafik garis.
7. **Template JasperReports** (`lap_laba_kotor.jrxml`) membaca bean yang sama sebagai *fields* (`$F{qty}`, `$F{totalModal}`, dst.) dan menghitung variabel ringkasan sendiri: `SUM_OMSET = Sum($F{totalOmset})`, `SUM_MODAL = Sum($F{totalModal})`, `SUM_LABA = Sum($F{labaKotor})` — konsisten dengan KPI form.
8. **TTD:** kartu finansial yang masuk ringkasan dialog TTD adalah $\sum labaKotor$ hasil langkah 5; saat persetujuan, `jumlahData` dan `totalFinansial` sidecar ditimpa ke nilai terbaru dari langkah yang sama (Bagian 4.10.5).

> [!WARNING]
> **Karakteristik penting (disengaja/terdokumentasi):** modal dihitung dari `buku.harga_beli` *saat ini*, bukan dari `detail_pembelian.harga_beli` historis. Artinya laba laporan periode lama dapat bergeser bila harga beli master diubah kemudian. Bandingkan `LapPendapatan`, yang memakai rumus sama (`(hargaJual − hargaBeli) × qty`) dari sumber yang sama persis — jadi kedua laporan selalu konsisten satu sama lain dalam satu periode/filter.

---

### 6A.4 Class Diagram — DAO, Koneksi & Utilitas

```mermaid
classDiagram
    class Koneksi {
        <<singleton>>
        -String URL
        -String USER
        -String PASS
        -Connection conn
        +Connection getConnection()$
    }
    class BukuDAO {
        <<interface>>
        +boolean insert(Buku)
        +boolean update(Buku)
        +boolean delete(int)
        +List~Buku~ getAll()
        +Buku getById(int)
        +List~Buku~ search(String)
        +List~Buku~ getAllByJenis(String)
        +List~Buku~ searchByJenis(String, String)
        +Buku getByKode(String)
        +List~LapStok~ lapDataBuku()
        +List~LapStok~ getStokMenipis()
        +List~LapGrafik~ countByKategori()
    }
    class PenjualanDAO {
        <<interface>>
        +int saveWithDetail(Penjualan, List~DetailPenjualan~)
        +Penjualan getByNoNota(String)
        +List~DetailPenjualan~ getDetailByPenjualan(int)
        +List~LapPenjualan~ lapPenjualan(LocalDate, LocalDate)
        +List~LapPenjualan~ lapPenjualanByUser(LocalDate, LocalDate, int)
        +List~LapPendapatan~ lapPendapatan(LocalDate, LocalDate)
        +List~LapLabaKotor~ lapLabaKotor(LocalDate, LocalDate)
        +List~LapTerlaris~ lapTerlaris(LocalDate, LocalDate)
        +List~LapGrafik~ omzetPerHari(LocalDate, LocalDate)
        +int itemTerjual(LocalDate, LocalDate)
    }
    class PembelianDAO {
        <<interface>>
        +int saveWithDetail(Pembelian, List~DetailPembelian~)
        +List~DetailPembelian~ getDetailByPembelian(int)
        +List~LapPembelian~ lapPembelian(LocalDate, LocalDate)
        +List~LapSupplier~ lapSupplier(LocalDate, LocalDate)
    }
    class ReturDAO {
        <<interface>>
        +boolean saveRetur(Retur)
        +int getReturQty(int, int)
        +List~LapRetur~ lapRetur(LocalDate, LocalDate)
    }
    class UserDAO {
        <<interface>>
        +boolean insert(User)
        +boolean update(User)
        +List~User~ getAll()
        +User getByUsername(String)
        +List~User~ search(String)
    }
    class KategoriDAO {
        <<interface>>
        +boolean insert(Kategori)
        +List~Kategori~ getAll()
        +List~Kategori~ search(String)
    }
    class PenerbitDAO {
        <<interface>>
        +boolean insert(Penerbit)
        +List~Penerbit~ getAll()
        +List~Penerbit~ search(String)
    }
    class SupplierDAO {
        <<interface>>
        +boolean insert(Supplier)
        +List~Supplier~ getAll()
        +List~Supplier~ search(String)
    }
    class NotaGenerator {
        +String next(String, String, String)$
    }
    class HashUtil {
        +String sha256(String)$
    }
    class PeriodeData {
        +LocalDate tanggalTerakhir()$
        +LocalDate awalBulanAktif()$
        +LocalDate akhirBulanAktif()$
        +String labelBulan(LocalDate)$
    }
    class RiwayatTtdStore {
        -Path root
        +Path pdfTarget(RiwayatTtd)
        +Path pngTarget(Path)
        +Path pngAdminTarget(Path)
        +byte[] bacaPng(RiwayatTtd)
        +byte[] bacaPngAdmin(RiwayatTtd)
        +void simpanSidecar(RiwayatTtd, Path)
        +List~RiwayatTtd~ bacaSemua()
        +RiwayatTtd cariAktif(String)
        +RiwayatTtd cariMenunggu(String)
        +boolean sudahDisetujui(String)
        +List~RiwayatTtd~ daftarMenunggu()
        +List~RiwayatTtd~ daftarDisetujui()
        +int tandaiDigantikan(String, String)
        +String pathRelatif(Path)
        +String kunci(String, String, LocalDate, LocalDate)$
    }
    class PendingTtdHelper {
        +List~PendingTtd~ hitungPengajuanMenunggu()$
        +List~PendingTtd~ hitungPengajuanMenunggu(RiwayatTtdStore)$
        +List~PendingTtd~ hitungPeriode(LocalDate, LocalDate)$
        +List~PendingTtd~ saring(List, RiwayatTtdStore)$
    }

    BukuDAOImpl ..|> BukuDAO : implements (pola sama untuk semua DAO)
    PenjualanDAOImpl ..> Koneksi : getConnection()
    PembelianDAOImpl ..> Koneksi : getConnection()
    ReturDAOImpl ..> Koneksi : getConnection()
    BukuDAOImpl ..> Koneksi : getConnection()
    UserDAOImpl ..> Koneksi : getConnection()
    NotaGenerator ..> Koneksi : query nomor terakhir
    PeriodeData ..> Koneksi : MAX tanggal union
    PendingTtdHelper ..> RiwayatTtdStore : daftarMenunggu()
    RiwayatTtdStore ..> RiwayatTtd : baca/tulis sidecar
```

**Pola yang berlaku untuk semua DAO:** metode menerima/mengembalikan POJO atau `List<DTO>`; koneksi diambil dari `Koneksi.getConnection()` (singleton tersinkronisasi, satu koneksi DB per proses); `PreparedStatement` di dalam *try-with-resources*; `SQLException` dibungkus ulang menjadi `RuntimeException` berpesan Bahasa Indonesia. Metode simpan transaksional (`saveWithDetail`, `saveRetur`) memakai pola khusus di 6A.7.

---

### 6A.5 Class Diagram — View Utama & Komponen TTD

```mermaid
classDiagram
    class Login {
        <<main>>
        +main(String[])
        -boolean autentikasi(String, String)
    }
    class LoginPage {
        -NeoField fUsername
        -NeoField fPassword
        +String username()
        +String password()
    }
    class RegisterPage
    class Sesi {
        +User userLogin$
        +String role$
        +boolean isAdmin()$
        +boolean isPimpinan()$
        +boolean bisaLihatSemuaLaporan()$
        +boolean bisaMengajukanTtd()$
        +boolean bisaMenyetujuiTtd()$
    }
    class MenuUtama {
        -SidebarButton btnDashboard
        -SidebarButton btnLaporan
        -NeoButton btnNotifikasi
        -Timer notifTimer
        +refreshNotifikasi()
        -tampilkanDashboard()
        -bukaLaporan(String, String, LocalDate, LocalDate)
        -bukaLaporanDariPending(PendingTtd)
    }
    class FormDashboard {
        -PenjualanDAO penjualanDAO
        -BukuDAO bukuDAO
    }
    class FormDashboardPimpinan {
        -RiwayatTtdStore ttdStore
        -Consumer~PendingTtd~ onPeriksa
        -buildPendingPanel(LocalDate, LocalDate)
        -buildRecentPanel()
        -sudahDisetujui(String, LocalDate, LocalDate)
    }
    class FormPenjualan {
        -List~CartRow~ cart
        +hitungTotal(double, double, double)$
        +validasiDiskon(double, double, double)$
        +validasiBayar(String, Double, double)$
        -doSimpan()
    }
    class FormPembelian
    class FormRetur
    class FormRiwayat
    class FormLaporan {
        -RiwayatTtdStore ttdStore
        -JTabbedPane tabCenter
        -TtdListPanel panelMenunggu
        -TtdListPanel panelArsip
        -Runnable onTtdChanged
        +muatData()
        +refreshStatusTtd()
        +doAjukanTtd()
        +doSetujuiPengajuan(RiwayatTtd)
        +buildParams()
        +buildParams(RiwayatTtd)
    }
    class TtdListPanel {
        <<inner class FormLaporan>>
        -boolean menunggu
        -JTable table
        -List~RiwayatTtd~ tampil
        +refresh()
        +dipilih() RiwayatTtd
    }
    class TandaTanganDialog {
        -SignaturePad signaturePad
        -String peran
        -boolean disetujui
        -byte[] ttdPng
        +boolean disetujui()
        +byte[] getTtdPng()
        +String getPeran()
    }
    class SignaturePad {
        -List strokes
        +boolean isEmpty()
        +void clear()
        +void undo()
        +byte[] toPngBytes()
        +void setPenColor(Color)
        +void setPenWidth(int)
    }
    class PendingTtdDialog {
        -List~PendingTtd~ tampil
        -Consumer~PendingTtd~ onPeriksa
    }
    class StrukDialog
    class FakturPembelianFormalDialog
    class ProfilSaya

    Login --> LoginPage : CardLayout
    Login --> RegisterPage : CardLayout
    Login --> MenuUtama : setelah autentikasi
    Login ..> Sesi : mengisi userLogin + role
    MenuUtama --> FormDashboard : Admin/Kasir
    MenuUtama --> FormDashboardPimpinan : Pimpinan
    MenuUtama --> FormLaporan : bukaLaporan(...)
    MenuUtama --> PendingTtdDialog : klik lonceng
    FormLaporan --> TtdListPanel : tab Menunggu/Arsip
    FormLaporan --> TandaTanganDialog : Ajukan / Setujui
    TandaTanganDialog --> SignaturePad : kanvas ttd_canvas
    FormLaporan --> RiwayatTtdStore : cari/simpan arsip
    FormDashboardPimpinan --> RiwayatTtdStore : daftarDisetujui
```

---

### 6A.6 Flowchart Alur Utama

#### A. Login, Sesi, dan Pembagian Role

```mermaid
flowchart TD
    A["SplashScreen: cek koneksi DB"] --> B{"Database terhubung?"}
    B -- "Tidak" --> B1["Pesan merah + tombol Tutup"]
    B -- "Ya" --> C["LoginPage: input username & password"]
    C --> D["UserDAO.getByUsername(username)"]
    D --> E{"User ditemukan?"}
    E -- "Tidak" --> E1["Error inline + shake"]
    E -- "Ya" --> F{"HashUtil.sha256(password) = password tersimpan?"}
    F -- "Tidak" --> E1
    F -- "Ya" --> G["Sesi.userLogin & Sesi.role diisi"]
    G --> H{"Role?"}
    H -- "Admin / Kasir" --> I["MenuUtama + FormDashboard umum"]
    H -- "Pimpinan" --> J["MenuUtama + FormDashboardPimpinan + lonceng notifikasi"]
    C -. "tombol DAFTAR AKUN" .-> K["RegisterPage: akun baru dipaksa role Kasir"]
```

#### B. Penjualan POS sampai Tersimpan (Transaksi ACID)

```mermaid
flowchart TD
    A["Cari barang (BukuDAO.search)"] --> B["Tambah ke keranjang: qty baru tidak boleh > stok terkini"]
    B --> C["Atur metode bayar, diskon % dan potongan Rp"]
    C --> D{"validasiDiskon: 0<=persen<=100 dan nominal<=sisa?"}
    D -- "Tidak" --> D1["Pesan error, transaksi batal"]
    D -- "Ya" --> E{"validasiBayar: Tunai bayar>=total?"}
    E -- "Tidak" --> E1["Pesan error, transaksi batal"]
    E -- "Ya" --> F["Cek ulang stok tiap item: BukuDAO.getById, qty<=stok?"]
    F -- "Tidak" --> F1["Pesan Stok tidak mencukupi"]
    F -- "Ya" --> G["NotaGenerator.next NJ: nomor nota hari ini berikutnya"]
    G --> H["PenjualanDAO.saveWithDetail dalam SATU transaksi"]
    H --> I{"Semua insert + update stok berhasil?"}
    I -- "Tidak" --> J["rollback: header, detail, dan stok kembali seperti semula"]
    I -- "Ya" --> K["commit -> StrukDialog (cetak/salin)"]
```

#### C. Laporan + Tanda Tangan Dua Tahap

```mermaid
flowchart TD
    A["FormLaporan: pilih jenis, filter, periode, Terapkan"] --> B["buildData() via DAO sesuai jenis"]
    B --> C["terapkanFilterJenis di memori (khusus laporan barang)"]
    C --> D["muatData: tabel preview + KPI + chart, lalu refreshStatusTtd() & refreshDaftarTtd()"]
    D --> E{"Role?"}
    E -- "Kasir" --> F["Pratinjau / Export PDF / Excel selesai (tanpa TTD)"]
    E -- "Admin" --> G{"Sudah ada arsip DISETUJUI?"}
    G -- "Ya" --> H["Banner Sudah disetujui -> Buka PDF final"]
    G -- "Belum" --> I["Ajukan TTD: gambar di SignaturePad"]
    I --> J["Export PDF pengajuan + simpan PNG Admin + sidecar MENUNGGU"]
    J --> K["Baru setelah itu: pengajuan MENUNGGU lama -> DIGANTIKAN"]
    E -- "Pimpinan" --> L{"Ada pengajuan MENUNGGU?"}
    L -- "Tidak" --> M["Banner belum ada pengajuan / tab Persetujuan kosong"]
    L -- "Ya" --> N["Tab Persetujuan TTD -> Setujui & Tandatangani"]
    N --> O["Muat data terbaru, gambar TTD Pimpinan"]
    O --> P["Export ulang ke .tmp dari data terbaru, simpan PNG Pimpinan"]
    P --> Q["Files.move REPLACE_EXISTING ke PDF yang sama"]
    Q --> R["Sidecar ditulis ulang: DISETUJUI + pimpinan + waktu + jumlah/total terbaru"]
```

---

### 6A.7 Algoritma per Modul (Detail Implementasi)

#### 1) Koneksi Database (`koneksi/Koneksi.java`)

- Konstanta: `URL = jdbc:mysql://localhost:3306/db_toko_buku?serverTimezone=Asia/Jakarta`, `USER = root`, `PASS = ""`.
- `getConnection()` tersinkronisasi (*synchronized*): koneksi dibuat malas (*lazy*) sekali via `DriverManager.getConnection(...)` dan dipakai ulang oleh seluruh DAO selama proses hidup; bila koneksi terputus (`isClosed()`), dibuat baru pada pemanggilan berikutnya.
- Splash startup memanggil koneksi lebih dulu; kegagalan ditampilkan eksplisit (bukan hang), sesuai perilaku di Bagian 4.12.

#### 2) Autentikasi & Registrasi

- Login (`view/Login.java`): `UserDAO.getByUsername` → bandingkan `HashUtil.sha256(passwordInput)` dengan hash tersimpan. Berhasil: `Sesi.userLogin` dan `Sesi.role` diisi, lalu `MenuUtama` dibuka. Gagal: error *inline* (label merah + animasi shake), tanpa dialog popup.
- `HashUtil.sha256`: `MessageDigest SHA-256` atas byte UTF-8, dirender heksadesimal lowercase dua digit per byte.
- Register (`RegisterPage`): menolak username yang sudah ada (`getByUsername != null`), memaksa role **Kasir**, dan menyimpan `HashUtil.sha256(password)`.
- Ubah password (`ProfilSaya`, `FormUser`): hash ulang hanya bila field password baru diisi; field kosong berarti password lama dipertahankan (alur update di `FormUser` membaca hash tersimpan sebelum menimpa).
- Setelah login, percabangan role sepenuhnya digerakkan `Sesi.role`: sidebar `MenuUtama` menyembunyikan modul terlarang, dashboard awal dipilih per role, dan `FormLaporan` hanya membuat tab/banner TTD untuk Admin/Pimpinan.

#### 3) Penjualan POS — Rumus dan Urutan Simpan

Istilah di `FormPenjualan` (semua penjumlahan awal dibaca dari keranjang `CartRow{idBuku, qty, hargaJual saat ditambahkan}`):

- `subtotal = Σ (qty × hargaJual)` — `hitungSubtotal()` menjumlahkan seluruh baris keranjang.
- `total = hitungTotal(subtotal, persen, nominal) = round(subtotal × (100 − persen)/100) − nominal` (metode statik yang juga diuji unit test). Pembulatan `Math.round` hanya pada komponen persen.
- `sisaSetelahPersen = subtotal − round(subtotal × persen/100)` menjadi batas validasi potongan nominal (`validasiDiskon`): persen harus 0–100, nominal harus 0 sampai sisa tersebut.
- Label diskon menampilkan `round(subtotal × persen/100) + nominal`; nilai disimpan ke kolom `penjualan.diskon` adalah jumlah rupiah itu (bukan persennya).
- Pembayaran: metode non-Tunai otomatis `bayar = total` (field bayar dinonaktifkan); Tunai wajib `bayar ≥ total` (`validasiBayar`), dan `kembalian = bayar − total`.
- Sebelum simpan, stok **dicek ulang dari database** per item (`BukuDAO.getById`): keranjang tidak boleh mengandalkan stok yang tampil saat pencarian.
- Nomor nota dari `NotaGenerator.next("NJ","penjualan","no_nota")`, lalu `PenjualanDAOImpl.saveWithDetail(...)` mengeksekusi dalam **satu transaksi**:
  1. `setAutoCommit(false)`;
  2. INSERT header `penjualan` + ambil *generated key* `id_penjualan`;
  3. untuk tiap detail: INSERT `detail_penjualan`, lalu `UPDATE buku SET stok = stok - ? WHERE id_buku = ? AND stok >= ?`;
  4. bila satu update stok memengaruhi 0 baris → lempar *exception* → **rollback total** (header, detail, dan stok baris sebelumnya kembali);
  5. sukses → `commit()`, `setAutoCommit(true)` di `finally`. Kegagalan rollback sendiri dilempar sebagai *RuntimeException* baru agar tidak tertelan.

#### 4) Pembelian & Faktur Formal

- Pola penyimpanan identik dengan penjualan (`PembelianDAOImpl.saveWithDetail`, nomor `FB-…`): INSERT header `pembelian`, INSERT tiap `detail_pembelian`, `UPDATE buku SET stok = stok + qty`, commit/rollback sebagai satu paket.
- Tab *Riwayat Faktur* membaca faktur tersimpan; membuka barisnya menampilkan `FakturPembelianFormalDialog` dari template JasperReports `faktur_pembelian.jrxml` (parameter: `NO_FAKTUR`, `TANGGAL`, `SUPPLIER`, `ALAMAT_SUPPLIER`, `TELP_SUPPLIER`, `PENERIMA`, `TOTAL`, dst.) dengan tombol Cetak dan Export PDF. Berbeda dengan dialog pratinjau lama, dialog formal ini yang dipakai untuk dokumen resmi.

#### 5) Retur Penjualan

- `FormRetur` memuat nota lewat `PenjualanDAO.getByNoNota` + `getDetailByPenjualan`. Kuantitas yang masih boleh diretur per item = `qty awal − ReturDAO.getReturQty(idPenjualan, idBuku)`, dengan `getReturQty = COALESCE(SUM(qty),0)` dari tabel `retur` — jadi retur sebagian berkali-kali tetap terlindungi dari retur berlebih.
- Simpan lewat `ReturDAOImpl.saveRetur` dalam satu transaksi: INSERT `retur` (nomor `RT-…` dari `NotaGenerator`) + `UPDATE buku SET stok = stok + qty`, commit/rollback.
- Laporan refund (`lapRetur`) mengambil harga jual historis dari `detail_penjualan` bila ada (`COALESCE((SELECT dp.harga_jual … LIMIT 1), b.harga_jual)`), lalu `totalRefund = qty × hargaJual` di Java.

#### 6) Mesin Laporan `FormLaporan` (di luar TTD)

- **Pemilihan data (`buildData`)** per jenis: Penjualan → `lapPenjualan` (Kasir: `lapPenjualanByUser` dengan `id_user` sesi); Laba Kotor → `lapLabaKotor`; Pendapatan → `lapPendapatan`; Pembelian → `lapPembelian`; Supplier → `lapSupplier` (LEFT JOIN: supplier tanpa transaksi pada periode tetap tampil dengan angka 0, urut total biaya menurun); Retur → `lapRetur`; Data Master → `BukuDAO.lapDataBuku()` (snapshot, tanpa parameter tanggal).
- **Validasi periode (`bacaPeriode`)**: diabaikan untuk Data Master (`butuhTanggal() == false`); untuk jenis lain kedua tanggal wajib terisi dan `dari ≤ sampai`, jika tidak dialog *Validasi Filter* muncul dan pemuatan dibatalkan. Tanggal akhir inklusif karena query memakai `DATE(tanggal) BETWEEN`.
- **Filter jenis barang**: khusus Data Master, Laba Kotor, dan Pendapatan (`perluFilterJenis()`); selain itu combo filter dipaksa “Semua”. Penyaringan di memori lewat `terapkanFilterJenis` (6A.3 butir 4).
- **KPI per jenis** (`updateKpiMetrics`, akumulasi dalam satu kali jalan atas `currentRawData` yang sudah terfilter):

  | Jenis | Total Finansial | Kartu volume | “Rata-rata” |
  |---|---|---|---|
  | Penjualan | $\sum total$ | “-” | rata-rata `total`/nota |
  | Laba Kotor | $\sum labaKotor$ | $\sum qty$ pcs | $\sum laba / \sum omset$ (%) |
  | Pendapatan | $\sum laba$ | $\sum qty$ pcs | rata-rata laba/item |
  | Pembelian | $\sum total$ | “-” | rata-rata per faktur |
  | Pengadaan Supplier | $\sum totalBiaya$ | $\sum totalPcs$ | rata-rata per mitra |
  | Retur Penjualan | $\sum totalRefund$ | $\sum qty$ pcs | rata-rata per retur |
  | Data Master | $\sum stok × hargaJual$ | $\sum stok$ pcs | rata-rata per judul |

- **Chart per jenis** (`updateChartVisual`, agregasi di memori dari data yang sama): Penjualan/Laba/Pendapatan/Pembelian = total finansial per hari (kunci `dd/MM`, grafik garis, satuan ribu/juta Rp sesuai jenis); Supplier = bar per supplier (total biaya, juta Rp); Retur = bar qty per judul (judul dipotong 16 karakter); Data Master = stok per kategori.
- **Export Excel** menulis *tabel preview yang sedang tampil* (`ExcelExporter.exportJTable(tblPreview, …)`) dengan judul jenis + periode — jadi hasil Excel selalu sama dengan yang terlihat di layar.
- **Preview/Export PDF** memakai `ReportHelper.show/exportPdf(jrxmlPath(), currentRawData, buildParams())`; `buildParams()` versi tanpa argumen mengambil arsip aktif (`cariAktif`) untuk kunci saat ini, sedangkan Kasir selalu `buildParams(null)` (label lama).

#### 7) Dashboard Umum vs Dashboard Pimpinan

- **Umum (`FormDashboard`, Admin/Kasir):** semua hitungan berbasis **hari ini** (`LocalDate.now()`): omzet hari ini dari `omzetPerHari(today, today)`, transaksi hari ini, `itemTerjual(today, today)`, tren 7 hari `omzetPerHari(today−6, today)`, terlaris `lapTerlaris(awalBulanIni, today)`, dan `BukuDAO.getStokMenipis()` (`stok <= 5`).
- **Pimpinan (`FormDashboardPimpinan`):** berbasis **bulan data terakhir**, bukan bulan kalender berjalan. `PeriodeData.tanggalTerakhir()` menjalankan `SELECT MAX(tanggal) FROM (MAX penjualan UNION ALL MAX pembelian UNION ALL MAX retur)`; bila tabel kosong/DB bermasalah, fallback ke hari ini agar UI tetap hidup. Dari acuan itu diturunkan awal/akhir bulan (`withDayOfMonth(1)` / `lengthOfMonth()`) untuk semua KPI, grafik 30 hari berakhir pada acuan, chips status (`RiwayatTtdStore.sudahDisetujui` per jenis; Data Master = Buku **dan** ATK), panel menunggu (`PendingTtdHelper.hitungPengajuanMenunggu(store)`), dan panel terbaru (`daftarDisetujui()`, maks. 5).

#### 8) Generator Nomor Dokumen (`NotaGenerator`)

- Satu metode tersinkronisasi `next(prefix, table, column)` dengan *allowlist* ketat tiga kombinasi sah — `("NJ","penjualan","no_nota")`, `("FB","pembelian","no_faktur")`, `("RT","retur","no_retur")` — kombinasi lain ditolak (`IllegalArgumentException`) sehingga nama tabel/kolom tidak pernah berasal dari input pengguna.
- Algoritma: format tanggal `yyyyMMdd` hari ini → query `SELECT <kolom> … WHERE <kolom> LIKE '<prefix>-<tanggal>-%' ORDER BY <kolom> DESC LIMIT 1` → urutan = suffix numerik terakhir + 1 (atau 1 bila belum ada hari ini) → format `PREFIX-yyyyMMdd-NNNN` (`%04d`).
- Sifatnya aman untuk satu proses JVM (*synchronized*); kolom `UNIQUE` pada ketiga tabel nomor adalah pengaman lapis kedua.

#### 9) Utilitas Arsip & Notifikasi TTD

- **`RiwayatTtdStore.kunci(jenis, filter, dari, sampai)`** = `KODE_JENIS|filter|dari|sampai` dengan `-` untuk tanggal null (snapshot). `kodeJenis` memetakan nama tampilan ke kode arsip (`PENJUALAN`, `LABA_KOTOR`, `PENDAPATAN`, `PEMBELIAN`, `SUPPLIER`, `RETUR`, `DATA_MASTER`; selain itu huruf/angka/underscore hasil normalisasi).
- `folder()`/`namaDasar()` memakai `getWaktuArsip()` (lihat 6A.2), fallback `now()` bila null; `bacaSemua()` menelusuri `*.properties` di bawah root dan mengurutkan menurun berdasarkan `getWaktuArsip()` (*nulls last*) — inilah yang membuat “terbaru per kunci” cukup dengan iterasi pertama yang cocok.
- `simpanSidecar`: mengisi `waktu` otomatis **hanya** bila status efektif `DISETUJUI` dan masih null (pengajuan `MENUNGGU` tidak pernah mendapat waktu approval palsu); menulis `waktu`/`waktu_admin` hanya bila tidak null; `file_pdf` selalu relatif terhadap root (`pathRelatif`, pemisah `/`).
- `daftarMenunggu()` memakai `LinkedHashMap.putIfAbsent` di atas urutan terbaru-dulu, menjamin satu kunci satu baris walau Ajukan Ulang sempat menyisakan dua `MENUNGGU` (misalnya `tandaiDigantikan` gagal).
- `PendingTtdHelper.hitungPengajuanMenunggu(store)` memetakan `daftarMenunggu()` lewat `PendingTtd.fromRiwayat` — dipakai lonceng, dialog notifikasi, dan panel dashboard Pimpinan. Metode lama `hitungPeriode(awal, sampai)` (membangun kandidat per jenis dari DAO lalu menyaring yang belum disetujui) dipertahankan hanya untuk kompatibilitas dan **tidak lagi dipakai UI**.

---

### 6A.8 Sequence & State Diagram Tanda Tangan Dua Tahap

```mermaid
sequenceDiagram
    participant Admin
    participant FL as FormLaporan (Admin)
    participant DLG as TandaTanganDialog
    participant RHS as RiwayatTtdStore
    participant RH as ReportHelper (JasperReports)
    participant Pim as FormLaporan (Pimpinan)
    participant FS as Filesystem arsip/

    Admin->>FL: klik Ajukan TTD / Ajukan Ulang
    FL->>DLG: buka mode Admin (nama Admin)
    Admin->>DLG: gambar coretan (warna/tebal/undo)
    DLG-->>FL: disetujui + byte[] PNG
    FL->>FL: buildParams(data MENUNGGU) + TTD_ADMIN_IMAGE dari kanvas
    FL->>RH: exportPdf(jrxml, data, params, pdfBaru)
    FL->>RHS: simpanPngAdmin(pdf, png) -> <nama>_admin.png
    FL->>RHS: simpanSidecar(data, pdf) status=MENUNGGU
    FL->>RHS: tandaiDigantikan(kunci, filePdfBaru) best-effort
    Pim->>RHS: cariMenunggu(kunci) + bacaPngAdmin
    Pim->>DLG: buka mode Pimpinan setelah memuat data terbaru
    Pim->>RH: exportPdf(..., <nama>.pdf.tmp) dari data terbaru
    Pim->>RHS: simpanPng(pdf, png) -> <nama>.png
    Pim->>FS: move tmp -> pdf (REPLACE_EXISTING)
    Pim->>RHS: simpanSidecar(data DISETUJUI, pdf yang sama)
```

```mermaid
stateDiagram-v2
    [*] --> MENUNGGU : Admin mengajukan (PDF pengajuan + PNG Admin)
    MENUNGGU --> DISETUJUI : Pimpinan menyetujui (PDF sama ditimpa, PNG Pimpinan)
    MENUNGGU --> DIGANTIKAN : Admin mengajukan ulang (pengajuan lama disembunyikan)
    MENUNGGU --> MENUNGGU : Ajukan Ulang membuat berkas baru, yang lama DIGANTIKAN
    DISETUJUI --> [*]
    DIGANTIKAN --> [*]
    note right of MENUNGGU
        Sidecar lama tanpa status dibaca sebagai DISETUJUI
        (arsip sebelum fitur dua tahap)
    end note
```

---

### 6A.9 Peta Navigasi Kode (Di Mana Mengubah Apa)

| Kebutuhan perubahan | Berkas utama yang disentuh |
|---|---|
| Aturan role/hak akses menu | `util/Sesi.java`, `view/MenuUtama.java` (sidebar & dashboard awal per role) |
| Alur login / register / ganti password | `view/Login.java`, `view/LoginPage.java`, `view/RegisterPage.java`, `view/ProfilSaya.java`, `util/HashUtil.java`, `dao/UserDAOImpl.java` |
| Rumus diskon/total POS | `view/FormPenjualan.java` (`hitungTotal`, `validasiDiskon`, `validasiBayar`, `doSimpan`) |
| Transaksi & pengurangan stok penjualan | `dao/PenjualanDAOImpl.saveWithDetail` |
| Restock pembelian & faktur formal | `view/FormPembelian.java`, `dao/PembelianDAOImpl.saveWithDetail`, template `faktur_pembelian.jrxml` |
| Validasi & penyimpanan retur | `view/FormRetur.java`, `dao/ReturDAOImpl` (`getReturQty`, `saveRetur`) |
| Master data (Buku/ATK/suplier/dll.) | `view/Form*.java` pasangannya + `dao/*DAOImpl.java` |
| Query/DTO laporan (termasuk Laba Kotor) | `dao/PenjualanDAOImpl.java`, `dao/PembelianDAOImpl.java`, `dao/ReturDAOImpl.java`, `dao/BukuDAOImpl.java`, kelas `model/Lap*.java` |
| KPI & chart Form Laporan | `view/FormLaporan.java` (`updateKpiMetrics`, `updateChartVisual`, `terapkanFilterJenis`, `buildData`) |
| Template & parameter PDF | `src/main/resources/reports/lap_*.jrxml`, defaults di `report/ReportHelper.java`, perakitan parameter di `FormLaporan.buildParams(...)` |
| Alur TTD (banner/tab/ajukan/setujui) | `view/FormLaporan.java` (`refreshStatusTtd`, `doAjukanTtd`, `doSetujuiPengajuan`, `TtdListPanel`, `terapkanPengajuan`) |
| Kanvas & dialog tanda tangan | `view/SignaturePad.java`, `view/TandaTanganDialog.java` |
| Format arsip sidecar & status | `util/RiwayatTtdStore.java`, `model/RiwayatTtd.java` |
| Lonceng, dialog notifikasi, panel dashboard Pimpinan | `view/MenuUtama.java` (`refreshNotifikasi`), `util/PendingTtdHelper.java`, `model/PendingTtd.java`, `view/PendingTtdDialog.java`, `view/FormDashboardPimpinan.java` |
| Periode “bulan data terakhir” | `util/PeriodeData.java` |
| Penomoran dokumen NJ/FB/RT | `util/NotaGenerator.java` (tiga kombinasi allowlist) |
| Export Excel laporan | `util/ExcelExporter.java` + pemanggil di `FormLaporan.doExportExcel()` |
| Unit test | `src/test/java/**` (khususnya `RiwayatTtdStoreTest`, `ReportCompilationTest`, `PendingTtdHelperTest`, `TandaTanganDialogTest`) |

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
