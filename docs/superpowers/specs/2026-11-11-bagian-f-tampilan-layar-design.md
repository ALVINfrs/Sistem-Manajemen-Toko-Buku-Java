# Bagian F Tampilan Layar Design

**Status:** Approved 2026-11-11
**Output:** `laporan/bagian-f-tampilan-layar.docx`,
`laporan/bagian-f-tampilan-layar.pdf`, `laporan/screenshots/*.png`

## Goal

Membuat dokumen akademik Indonesia hanya untuk bagian **F. Tampilan Layar**
skripsi/KKP, mencakup seluruh tampilan aplikasi dari splash sampai layar
terakhir. Screenshot diambil dari aplikasi yang berjalan dengan data seed,
lalu disusun dengan format skripsi: Times New Roman 12 pt, spasi 1,5, A4,
margin mengikuti dokumen asli, caption dan sumber di bawah gambar.

## Non-goals

- Tidak menulis bagian skripsi lain, daftar gambar, atau bab pembuka.
- Tidak mengubah kode aplikasi, skema database, atau data seed.
- Tidak memakai Microsoft Word atau LibreOffice.
- Tidak menambah dependensi baru ke `pom.xml`.
- Tidak mengganti tampilan atau tema aplikasi.

## Keputusan yang Sudah Dikunci

| Hal | Keputusan |
|-----|-----------|
| Format output | DOCX + PDF |
| Library DOCX | Python `python-docx` |
| Library PDF | Python `reportlab` + TTF Times New Roman dari Windows |
| Pemeriksaan PDF | `pymupdf` |
| Screenshot | Java Robot, client area aplikasi |
| Nomor gambar | Mulai ulang `Gambar 4.1` sampai `Gambar 4.29` |
| Tahun sumber | `Sumber : Dokumen Pribadi (2026)` |
| Role screenshot | Admin |
| Awal dokumen | Langsung `F. Tampilan Layar`, tanpa judul bab |
| Cakupan | Semua layar utama + dialog penting |
| Lokasi output | `laporan/`, folder di-`.gitignore` |
| Nomor halaman | Field PAGE, kanan atas, mulai 1 |

## Referensi Gaya Dokumen Asli

Sumber: `C:\Users\alvin\Downloads\COPY FINAL KKP.pdf`, halaman PDF 52-57
(halaman cetak 48-53).

Hasil pengukuran:

- Halaman A4: `595,32 x 841,92 pt` (21 x 29,7 cm).
- Margin kiri: sekitar 113,4 pt (4 cm).
- Margin kanan: sekitar 99,2 pt (3,5 cm).
- Margin atas: sekitar 113,4 pt (4 cm).
- Margin bawah: sekitar 85,05 pt (3 cm).
- Body: Times New Roman 12 pt, spasi 1,5 (jarak baris 20,7 pt), justify.
- Heading `F. Tampilan Layar`: TNR 12 bold, indent kiri sekitar 18 pt
  (0,63 cm).
- Subjudul bernomor: TNR 12 bold, indent kiri sekitar 36 pt (1,27 cm).
- Blok isi: indent kiri 56,7 pt (2 cm), baris pertama tambah 28,35 pt
  (1 cm). Blok ini lebih sempit dari margin halaman agar teks dan gambar
  memiliki tepi kiri yang sama.
- Gambar asli: lebar sekitar 11,1 cm, di tengah blok isi.
- Caption: TNR 12, di tengah, spasi tunggal, contoh
  `Gambar 4. 26 Tampilan Login`.
- Sumber: TNR 12, di tengah, spasi tunggal, contoh
  `Sumber : Dokumen Pribadi (2024)`.
- Nomor halaman: TNR 11, kanan atas, sekitar 1,6 cm dari tepi atas.

Dokumen baru memakai `Gambar 4.1` tanpa spasi setelah titik, sesuai pilihan
pengguna. Jarak dan ukuran lain mengikuti pengukuran di atas.

## Daftar Tampilan dan Gambar

| Gambar | File screenshot | Judul subbagian | Caption |
|--------|-----------------|-----------------|---------|
| 4.1 | `01-splash.png` | Tampilan Splash | Gambar 4.1 Splash |
| 4.2 | `02-login.png` | Tampilan Login | Gambar 4.2 Login |
| 4.3 | `03-register.png` | Tampilan Register | Gambar 4.3 Register |
| 4.4 | `04-menu-utama.png` | Tampilan Menu Utama | Gambar 4.4 Menu Utama |
| 4.5 | `05-daftar-buku.png` | Tampilan Daftar Buku | Gambar 4.5 Daftar Buku |
| 4.6 | `06-daftar-kategori.png` | Tampilan Daftar Kategori | Gambar 4.6 Daftar Kategori |
| 4.7 | `07-daftar-penerbit.png` | Tampilan Daftar Penerbit | Gambar 4.7 Daftar Penerbit |
| 4.8 | `08-daftar-supplier.png` | Tampilan Daftar Supplier | Gambar 4.8 Daftar Supplier |
| 4.9 | `09-daftar-atk.png` | Tampilan Daftar ATK | Gambar 4.9 Daftar ATK |
| 4.10 | `10-daftar-user.png` | Tampilan Daftar User | Gambar 4.10 Daftar User |
| 4.11 | `11-penjualan-pos.png` | Tampilan Penjualan (POS) | Gambar 4.11 Penjualan (POS) |
| 4.12 | `12-struk-penjualan.png` | Tampilan Struk Penjualan | Gambar 4.12 Struk Penjualan |
| 4.13 | `13-pembelian-input.png` | Tampilan Input Pembelian | Gambar 4.13 Input Pembelian |
| 4.14 | `14-riwayat-faktur.png` | Tampilan Riwayat Faktur Pembelian | Gambar 4.14 Riwayat Faktur Pembelian |
| 4.15 | `15-faktur-pembelian.png` | Tampilan Faktur Pembelian | Gambar 4.15 Faktur Pembelian |
| 4.16 | `16-retur-input.png` | Tampilan Input Retur | Gambar 4.16 Input Retur |
| 4.17 | `17-riwayat-retur.png` | Tampilan Riwayat Retur | Gambar 4.17 Riwayat Retur |
| 4.18 | `18-struk-retur.png` | Tampilan Struk Retur | Gambar 4.18 Struk Retur |
| 4.19 | `19-riwayat-nota.png` | Tampilan Riwayat Nota | Gambar 4.19 Riwayat Nota |
| 4.20 | `20-laporan-penjualan.png` | Tampilan Laporan Penjualan | Gambar 4.20 Laporan Penjualan |
| 4.21 | `21-laporan-laba-kotor.png` | Tampilan Laporan Laba Kotor | Gambar 4.21 Laporan Laba Kotor |
| 4.22 | `22-laporan-pendapatan.png` | Tampilan Laporan Pendapatan | Gambar 4.22 Laporan Pendapatan |
| 4.23 | `23-laporan-pembelian.png` | Tampilan Laporan Pembelian | Gambar 4.23 Laporan Pembelian |
| 4.24 | `24-laporan-supplier.png` | Tampilan Laporan Pengadaan Supplier | Gambar 4.24 Laporan Pengadaan Supplier |
| 4.25 | `25-laporan-retur.png` | Tampilan Laporan Retur Penjualan | Gambar 4.25 Laporan Retur Penjualan |
| 4.26 | `26-laporan-buku.png` | Tampilan Laporan Data Master Barang (Buku) | Gambar 4.26 Laporan Data Master Barang |
| 4.27 | `27-laporan-atk.png` | Tampilan Laporan Data Master Barang (ATK) | Gambar 4.27 Laporan Data Master Barang ATK |
| 4.28 | `28-grafik-laporan.png` | Tampilan Grafik Laporan Penjualan | Gambar 4.28 Grafik Laporan Penjualan |
| 4.29 | `29-profil-saya.png` | Tampilan Profil Saya | Gambar 4.29 Profil Saya |

## Cara Pengambilan Screenshot

- Probe Java sementara, di luar repo:
  `C:\Users\alvin\AppData\Local\Temp\opencode\laporan-f\ProbeFShots.java`.
- `Sesi.userLogin = new User(1, "admin", "", "Administrator", "Admin")`
  dan `Sesi.role = "admin"` sebelum membuka `MenuUtama`.
- Frame utama di-maximize (`MAXIMIZED_BOTH`) pada layar 1366x768; client
  area sekitar 1366x690 karena title bar tetap di luar capture.
- Screenshot diambil dari `JFrame.getContentPane()` atau
  `JDialog.getContentPane()`, bukan seluruh layar. Hasilnya tanpa title bar
  dan tanpa taskbar.
- Splash adalah `JWindow` berukuran tetap 900x560; screenshot diambil dari
  content pane-nya.
- Dialog diambil dari content pane dialog, tanpa title bar.
- Data diambil dari seed yang sudah ada. Probe hanya membaca database.
- POS diisi barang ke keranjang tanpa menekan `Bayar / Simpan`.
- Pembelian hanya menambah item ke draft, tanpa menekan `Simpan`.
- Retur hanya memilih nota, tanpa menekan `Simpan & Cetak`.
- Laporan hanya mengganti filter dan tab, tanpa menekan tombol ekspor.
- Setelah probe selesai, jumlah data harus tetap: users 2, buku 80,
  penjualan 785, pembelian 36, retur 20.

## Format Dokumen

- A4, margin kiri 4 cm, atas 4 cm, kanan 3,5 cm, bawah 3 cm.
- Header 1,5 cm; nomor halaman kanan atas, TNR 11, field PAGE.
- Body TNR 12, spasi 1,5, justify, tanpa jarak sebelum/sesudah.
- Heading F: TNR 12 bold, indent 0,63 cm.
- Subjudul: TNR 12 bold, indent 1,27 cm, jarak sebelum 12 pt.
- Body: indent kiri 2 cm, baris pertama 1 cm.
- Gambar layar penuh: lebar 11 cm; dialog: 7-9 cm sesuai rasio, maksimum
  tinggi sekitar 10 cm.
- Gambar, caption, dan sumber dibuat dalam satu blok `KeepTogether` agar
  tidak terpisah halaman.
- Caption dan sumber: TNR 12, tengah, spasi tunggal; sumber berjarak 12 pt
  setelahnya.
- Tidak ada halaman kosong, tidak ada gambar terpotong, tidak ada teks
  meluber ke margin.

## Aturan Penulisan

- Bahasa Indonesia akademik, kalimat sederhana, tidak memakai gaya promosi.
- Setiap subbagian 2-4 kalimat, boleh 1-2 paragraf pendek.
- Jelaskan fungsi layar, komponen yang terlihat, dan alur singkat.
- Sebut label tombol/field apa adanya, misalnya `MASUK`, `Tambah`,
  `Bayar / Simpan`, `Riwayat Faktur`, `Buka Faktur`.
- Sebut pembatasan role admin bila relevan.
- Hindari kata pengisi seperti "seamless", "powerful", "mudah dan cepat",
  "pada era digital", serta pengulangan "selain itu".
- Jangan menulis "pada gambar di atas"; caption sudah menjelaskan gambar.
- Jangan mengarang fitur yang tidak ada di aplikasi.

## Tools

```powershell
python -m pip install python-docx reportlab pymupdf
```

- Java JDK 25 dan classpath Maven sudah tersedia.
- Font: `C:\Windows\Fonts\times.ttf`, `timesbd.ttf`, `timesi.ttf`,
  `timesbi.ttf`.
- Word dan LibreOffice tidak dipakai.

## Acceptance Criteria

1. Ada 29 screenshot di `laporan/screenshots/`, semuanya client area,
   tanpa title bar/taskbar, dan menampilkan data seed.
2. DOCX dan PDF berisi 29 subbagian dengan caption `Gambar 4.1` sampai
   `Gambar 4.29` dan 29 baris `Sumber : Dokumen Pribadi (2026)`.
3. DOCX memakai A4, margin yang ditetapkan, TNR 12, spasi 1,5, dan nomor
   halaman kanan atas.
4. PDF memakai ukuran dan margin yang sama, font Times New Roman
   ter-embed, 29 gambar, dan nomor halaman.
5. Tidak ada data database yang berubah setelah pengambilan screenshot.
6. `laporan/` masuk `.gitignore`; tidak ada script probe/generator di repo.
7. Tidak ada perubahan pada kode aplikasi atau `pom.xml`.
