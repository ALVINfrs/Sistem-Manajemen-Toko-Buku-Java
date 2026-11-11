# Bagian F Tampilan Layar Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:subagent-driven-development (recommended) or superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** Membuat dokumen bagian F "Tampilan Layar" berisi 29 screenshot aplikasi, dalam format DOCX dan PDF sesuai format skripsi.

**Architecture:** Screenshot diambil lewat probe Java Robot sementara yang membuka frame aplikasi dan menangkap client area. Naskah, caption, dan daftar gambar disimpan dalam satu `content.py`; `generate_docx.py` memakai `python-docx`, sedangkan `generate_pdf.py` memakai ReportLab dengan data yang sama. Semua output masuk `laporan/` yang di-ignore.

**Tech Stack:** Java 25 + Robot, Python 3.14, `python-docx`, `reportlab`, `pymupdf`, Pillow, MySQL seed `db_toko_buku`.

**Spec:** `docs/superpowers/specs/2026-11-11-bagian-f-tampilan-layar-design.md`

## Global Constraints

- Hanya bagian **F. Tampilan Layar**; tidak menulis bagian skripsi lain.
- 29 gambar, caption `Gambar 4.1` sampai `Gambar 4.29`.
- Sumber setiap gambar: `Sumber : Dokumen Pribadi (2026)`.
- A4; margin kiri 4 cm, atas 4 cm, kanan 3,5 cm, bawah 3 cm.
- Times New Roman 12 pt; spasi 1,5; body justify.
- Heading F indent 0,63 cm; subjudul indent 1,27 cm; body indent kiri 2 cm dan baris pertama 1 cm.
- Gambar layar penuh 11 cm; dialog 7-9 cm; caption dan sumber di tengah, spasi tunggal.
- Screenshot role admin, client area saja, tanpa title bar/taskbar.
- Splash diambil pada ukuran tetap 900x560; window utama di-maximize
  1366x720, sehingga client area sekitar 1366x690 (mengikuti title bar).
- Output: `laporan/bagian-f-tampilan-layar.docx`,
  `laporan/bagian-f-tampilan-layar.pdf`, `laporan/screenshots/*.png`.
- `laporan/` wajib masuk `.gitignore`; tidak ada script probe/generator di repo.
- Tidak mengubah kode aplikasi, `pom.xml`, skema database, atau data seed.
- Tidak memakai Word, LibreOffice, atau library JavaScript.
- Data setelah screenshot harus tetap: users 2, buku 80, penjualan 785,
  pembelian 36, retur 20.
- Gunakan Bahasa Indonesia akademik yang sederhana; hindari gaya promosi dan
  frasa khas AI.

## Review Focus

- Screenshot tidak boleh memuat title bar, taskbar, atau jendela lain; cek
  bounds client area dan periksa visual setiap file.
- Tabel dan grafik tidak boleh kosong; tunggu load dan pastikan row count
  lebih dari nol sebelum capture.
- Caption harus berurutan dan cocok dengan file gambar; verifikasi otomatis
  29 caption dan 29 sumber.
- Font PDF harus Times New Roman ter-embed; spasi baris harus sekitar 20,7 pt,
  bukan leading default ReportLab.
- Database tidak boleh berubah; probe hanya membaca, dan POS/pembelian/retur
  tidak boleh menekan tombol simpan.
- Gambar, caption, dan sumber tidak boleh terpisah halaman; gunakan
  `KeepTogether` atau `keep_with_next`.
- Isi DOCX dan PDF harus identik karena memakai `content.py` yang sama;
  bandingkan judul, caption, dan jumlah gambar setelah generate.

---

## File Structure

**Repo (tracked):**
- `docs/superpowers/specs/2026-11-11-bagian-f-tampilan-layar-design.md` (sudah ada)
- `docs/superpowers/plans/2026-11-11-bagian-f-tampilan-layar.md` (file ini)
- `.gitignore` (tambah `laporan/`)

**Output (ignored):**
- `laporan/screenshots/01-splash.png` ... `29-profil-saya.png`
- `laporan/bagian-f-tampilan-layar.docx`
- `laporan/bagian-f-tampilan-layar.pdf`

**Temp (tidak masuk repo):**
- `C:\Users\alvin\AppData\Local\Temp\opencode\laporan-f\ProbeFShots.java`
- `C:\Users\alvin\AppData\Local\Temp\opencode\laporan-f\cp.txt`
- `C:\Users\alvin\AppData\Local\Temp\opencode\laporan-f\content.py`
- `C:\Users\alvin\AppData\Local\Temp\opencode\laporan-f\test_content.py`
- `C:\Users\alvin\AppData\Local\Temp\opencode\laporan-f\generate_docx.py`
- `C:\Users\alvin\AppData\Local\Temp\opencode\laporan-f\check_docx.py`
- `C:\Users\alvin\AppData\Local\Temp\opencode\laporan-f\generate_pdf.py`
- `C:\Users\alvin\AppData\Local\Temp\opencode\laporan-f\check_pdf.py`
- `C:\Users\alvin\AppData\Local\Temp\opencode\laporan-f\preview\`

---

### Task 1: Workspace, tools, ignore rule, dan commit plan

**Files:**
- Modify: `.gitignore`
- Create: `laporan/`, `laporan/screenshots/`
- Create: `C:\Users\alvin\AppData\Local\Temp\opencode\laporan-f\`
- Add: spec dan plan di `docs/superpowers/`

**Interfaces:**
- Produces: environment Python dengan `docx`, `reportlab`, `fitz`, `PIL`;
  folder output yang sudah ada.

- [ ] **Step 1: Pasang tools Python**

```powershell
python -m pip install python-docx reportlab pymupdf
```

Expected: `Successfully installed ...` tanpa error.

- [ ] **Step 2: Verifikasi import**

```powershell
python -c "import docx, reportlab, fitz, PIL; print('TOOLS-OK')"
```

Expected: `TOOLS-OK`.

- [ ] **Step 3: Tambah aturan ignore**

Tambahkan di akhir `.gitignore`:

```gitignore
# Dokumen laporan dan screenshot (generated)
laporan/
```

- [ ] **Step 4: Buat folder output dan temp**

```powershell
New-Item -ItemType Directory -Force laporan\screenshots | Out-Null
New-Item -ItemType Directory -Force "$env:TEMP\opencode\laporan-f" | Out-Null
git check-ignore laporan\screenshots\test.png
```

Expected: `git check-ignore` mengeluarkan path
`laporan/screenshots/test.png` dan exit code 0.

- [ ] **Step 5: Commit spec, plan, dan .gitignore**

```powershell
git add .gitignore docs/superpowers/specs/2026-11-11-bagian-f-tampilan-layar-design.md docs/superpowers/plans/2026-11-11-bagian-f-tampilan-layar.md
git commit -m "docs: add bagian F tampilan layar plan and ignore laporan output"
```

**DoD Task 1:**
- [ ] `TOOLS-OK` tercetak.
- [ ] `laporan/screenshots/` ada dan `laporan/` ter-ignore.
- [ ] Spec, plan, dan `.gitignore` ter-commit.
- [ ] `git status --short` bersih.

---

### Task 2: Probe skeleton dan screenshot auth

**Files:**
- Create: `C:\Users\alvin\AppData\Local\Temp\opencode\laporan-f\ProbeFShots.java`
- Create: `C:\Users\alvin\AppData\Local\Temp\opencode\laporan-f\cp.txt`
- Output: `laporan/screenshots/01-splash.png`, `02-login.png`,
  `03-register.png`

**Interfaces:**
- Consumes: classpath dari `target/classes` dan dependensi Maven.
- Produces: `ProbeFShots` dengan mode `splash` dan `auth`; helper
  `capture(Component, String)` dan `findButton(Container, String)`.

- [ ] **Step 1: Buat classpath dependensi**

```powershell
mvn -q dependency:build-classpath "-Dmdep.outputFile=$env:TEMP\opencode\laporan-f\cp.txt"
Get-Content "$env:TEMP\opencode\laporan-f\cp.txt" | Measure-Object -Character
```

Expected: file ada dan berisi classpath (lebih dari 1000 karakter).

- [ ] **Step 2: Tulis probe mode splash dan auth**

Struktur wajib:

```java
package view;

public class ProbeFShots {
    static final String OUT =
        "E:\\Sistem-Informasi-Manajemen-Toko-Buku\\laporan\\screenshots";

    static void capture(java.awt.Component c, String file) throws Exception {
        javax.swing.SwingUtilities.invokeAndWait(c::repaint);
        Thread.sleep(300);
        java.awt.Rectangle r = new java.awt.Rectangle(
                c.getLocationOnScreen(), c.getSize());
        java.awt.image.BufferedImage img =
                new java.awt.Robot().createScreenCapture(r);
        javax.imageio.ImageIO.write(img, "png",
                new java.io.File(OUT, file));
    }

    static javax.swing.JButton findButton(java.awt.Container root,
            String text) { /* rekursif mencari JButton bertext sama */ }

    public static void main(String[] args) throws Exception {
        util.NeoBrutalTheme.apply();
        switch (args[0]) {
            case "splash" -> { /* SplashScreen, start(), capture 01 */ }
            case "auth" -> { /* Login, maximize, capture 02; klik btnDaftar, capture 03 */ }
            default -> throw new IllegalArgumentException(args[0]);
        }
        System.out.println("OK " + args[0]);
        System.exit(0);
    }
}
```

- Mode `splash`: buat `new SplashScreen(() -> {})`, panggil `start()`,
  tunggu 900 ms, capture content pane, simpan `01-splash.png`.
- Mode `auth`: buat `Login`, `setExtendedState(JFrame.MAXIMIZED_BOTH)`,
  `setVisible(true)`, tunggu 1200 ms, capture content pane ke
  `02-login.png`. Cari tombol bernama `btnDaftar` lewat reflection atau
  `findButton` dengan teks `DAFTAR AKUN`, klik, tunggu 900 ms, capture
  `03-register.png`.
- Jangan menekan tombol `MASUK`, `BUAT AKUN`, atau mengisi field.

- [ ] **Step 3: Compile probe**

```powershell
$cp = "target\classes;" + (Get-Content "$env:TEMP\opencode\laporan-f\cp.txt" -Raw).Trim()
javac -encoding UTF-8 -cp $cp -d "$env:TEMP\opencode\laporan-f" "$env:TEMP\opencode\laporan-f\ProbeFShots.java"
```

Expected: tidak ada error kompilasi.

- [ ] **Step 4: Jalankan mode splash dan auth**

```powershell
$cp = "target\classes;" + (Get-Content "$env:TEMP\opencode\laporan-f\cp.txt" -Raw).Trim()
java -cp "$env:TEMP\opencode\laporan-f;$cp" view.ProbeFShots splash
java -cp "$env:TEMP\opencode\laporan-f;$cp" view.ProbeFShots auth
```

Expected: `OK splash`, `OK auth`, tiga file PNG terbentuk.

- [ ] **Step 5: Cek dimensi dan visual**

```powershell
python -c "from PIL import Image; import glob; [print(p, Image.open(p).size) for p in glob.glob(r'laporan\screenshots\0[1-3]-*.png')]"
```

Expected: splash `900x560`; login dan register lebar `1366`, tinggi
`650-720` (client area setelah maximize).
Baca ketiga file dengan tool `read`; pastikan tidak ada title bar/taskbar,
tidak ada jendela lain, dan data tampil.

**DoD Task 2:**
- [ ] Probe compile tanpa error.
- [ ] 3 PNG ada, ukuran sesuai.
- [ ] Visual bersih, tanpa title bar/taskbar.
- [ ] Database belum berubah.

---

### Task 3: Screenshot menu utama, master, dan transaksi

**Files:**
- Modify: `C:\Users\alvin\AppData\Local\Temp\opencode\laporan-f\ProbeFShots.java`
- Output: `04-menu-utama.png` sampai `19-riwayat-nota.png`

**Interfaces:**
- Consumes: helper dari Task 2.
- Produces: mode `main`; 16 PNG baru; field navigation lewat reflection.

- [ ] **Step 1: Tambah mode main dan navigasi sidebar**

```java
util.Sesi.userLogin = new model.User(1, "admin", "", "Administrator", "Admin");
util.Sesi.role = "admin";
MenuUtama menu = new MenuUtama();
menu.setExtendedState(javax.swing.JFrame.MAXIMIZED_BOTH);
menu.setVisible(true);
menu.toFront();
Thread.sleep(1500);

static void clickField(Object owner, String name) throws Exception {
    java.lang.reflect.Field f = owner.getClass().getDeclaredField(name);
    f.setAccessible(true);
    ((javax.swing.JButton) f.get(owner)).doClick();
}

static Object field(Object owner, String name) throws Exception {
    java.lang.reflect.Field f = owner.getClass().getDeclaredField(name);
    f.setAccessible(true);
    return f.get(owner);
}

// Form aktif ada di dalam MotionPanel `content` milik MenuUtama.
static java.awt.Component currentForm(MenuUtama menu) throws Exception {
    java.awt.Container content = (java.awt.Container) field(menu, "content");
    return content.getComponent(0);
}
```

Gunakan `field(currentForm(menu), "tblHasil")`,
`field(currentForm(menu), "txtCari")`, dan seterusnya untuk mengakses
komponen privat form. Untuk field `JTable`/`JComboBox`/`JTabbedPane`,
cast ke tipe yang sesuai.

- [ ] **Step 2: Capture dashboard dan enam master**

Urutan:

1. `04-menu-utama.png`: dashboard default setelah MenuUtama tampil.
2. `05-daftar-buku.png`: `clickField(menu, "btnBuku")`, tunggu 1200 ms.
3. `06-daftar-kategori.png`: `btnKategori`.
4. `07-daftar-penerbit.png`: `btnPenerbit`.
5. `08-daftar-supplier.png`: `btnSupplier`.
6. `09-daftar-atk.png`: `btnAtk`.
7. `10-daftar-user.png`: `btnUser`.

Setiap capture memakai `capture(menu.getContentPane(), file)`.

- [ ] **Step 3: Capture POS dan struk penjualan**

1. `clickField(menu, "btnPenjualan")`, tunggu 1200 ms.
2. Cari `JTextField` bernama `cari`; isi `"pulpen"`, tunggu 800 ms.
3. Cari tabel katalog pertama (`tblHasil`), pilih baris 0, klik tombol
   bertext `Tambah`, tunggu 500 ms.
4. Capture `11-penjualan-pos.png`.
5. Ambil penjualan terbaru lewat DAO:

```java
var pdao = new dao.PenjualanDAOImpl();
var head = pdao.listTerbaru(1).get(0);
var items = pdao.getDetailByPenjualan(head.getIdPenjualan());
```

6. Tampilkan `StrukDialog` dengan owner `menu`, kasir `"Administrator"`,
   pelanggan `"-"`, diskon 0. Jadwalkan `javax.swing.Timer(900, ...)` untuk
   capture content pane dialog ke `12-struk-penjualan.png`, lalu dispose.
7. Jangan menekan `Bayar / Simpan`.

- [ ] **Step 4: Capture pembelian, riwayat faktur, dan faktur formal**

1. `btnPembelian`, tunggu 1200 ms.
2. Pilih supplier index 1 pada `JComboBox` pertama; pilih baris 0 tabel
   katalog; isi `txtQty` dengan `"2"`; klik `Tambah ke Faktur`; tunggu.
3. Capture `13-pembelian-input.png`.
4. Cari `JTabbedPane` bernama `tabPembelian`; `setSelectedIndex(1)`;
   tunggu 1200 ms; capture `14-riwayat-faktur.png`.
5. Ambil pembelian terbaru lewat `PembelianDAO.search("")`, lalu
   `getDetailByPembelian` dan `SupplierDAO.getById`.
6. Tampilkan `FakturPembelianFormalDialog`; Timer 900 ms capture ke
   `15-faktur-pembelian.png`, lalu dispose.
7. Jangan menekan `Simpan`.

- [ ] **Step 5: Capture retur, riwayat retur, dan struk retur**

1. `btnRetur`, tunggu 1200 ms.
2. Pilih baris 0 pada tabel nota untuk memuat item; capture
   `16-retur-input.png`.
3. Cari `JTabbedPane` di FormRetur; `setSelectedIndex(1)`; tunggu 1200 ms;
   capture `17-riwayat-retur.png`.
4. Ambil retur terbaru lewat `ReturDAO.getAll()`; tampilkan
   `StrukReturDialog` dengan petugas `"Administrator"` dan pelanggan
   `"Pelanggan"`; Timer 900 ms capture `18-struk-retur.png`, lalu dispose.
5. Jangan menekan `Simpan & Cetak`.

- [ ] **Step 6: Capture riwayat nota**

1. `btnRiwayat`, tunggu 1200 ms.
2. Capture `19-riwayat-nota.png`.

- [ ] **Step 7: Jalankan probe main dan verifikasi**

```powershell
$cp = "target\classes;" + (Get-Content "$env:TEMP\opencode\laporan-f\cp.txt" -Raw).Trim()
java -cp "$env:TEMP\opencode\laporan-f;$cp" view.ProbeFShots main
```

Expected: `OK main`; 16 file baru; tidak ada exception.

- [ ] **Step 8: Cek database tidak berubah**

```powershell
& 'C:\xampp\mysql\bin\mysql.exe' -u root db_toko_buku -N -e "SELECT COUNT(*) FROM users; SELECT COUNT(*) FROM buku; SELECT COUNT(*) FROM penjualan; SELECT COUNT(*) FROM pembelian; SELECT COUNT(*) FROM retur;"
```

Expected: `2`, `80`, `785`, `36`, `20`.

- [ ] **Step 9: Cek visual**

Baca `04`-`19` dengan tool `read`. Pastikan tabel terisi, tidak ada panel
terpotong, dialog tampil penuh, dan tidak ada title bar/taskbar.

**DoD Task 3:**
- [ ] `OK main` dan 16 PNG baru.
- [ ] Semua tabel berisi data seed.
- [ ] DB tetap 2/80/785/36/20.
- [ ] Visual bersih.

---

### Task 4: Screenshot laporan dan profil

**Files:**
- Modify: `ProbeFShots.java` (mode `reports`)
- Output: `20-laporan-penjualan.png` sampai `29-profil-saya.png`

**Interfaces:**
- Consumes: mode main dan helper capture.
- Produces: 10 PNG baru; total 29 screenshot.

- [ ] **Step 1: Buka laporan**

```java
clickField(menu, "btnLaporan");
Thread.sleep(1500);
```

Cari `JComboBox` bernama `jenis_laporan` dan `filter_jenis`.

- [ ] **Step 2: Capture tujuh jenis laporan**

Untuk setiap nilai, set `jenis_laporan`, tunggu 1000 ms, capture:

| File | Nilai combo |
|------|-------------|
| `20-laporan-penjualan.png` | `Penjualan` |
| `21-laporan-laba-kotor.png` | `Laba Kotor / Margin` |
| `22-laporan-pendapatan.png` | `Pendapatan` |
| `23-laporan-pembelian.png` | `Pembelian` |
| `24-laporan-supplier.png` | `Pengadaan Supplier` |
| `25-laporan-retur.png` | `Retur Penjualan` |
| `26-laporan-buku.png` | `Data Master Barang` + filter `Buku` |

- [ ] **Step 3: Capture data master ATK**

Dengan jenis `Data Master Barang`, set `filter_jenis` ke `ATK`, tunggu,
capture `27-laporan-atk.png`.

- [ ] **Step 4: Capture grafik**

Set jenis `Penjualan`; cari `JTabbedPane` di FormLaporan; pilih index 1
(`Kurva & Grafik Visual`); tunggu 1200 ms; capture
`28-grafik-laporan.png`.

- [ ] **Step 5: Capture profil**

Tampilkan `new ProfilSaya(menu, () -> {})`; Timer 900 ms capture content
pane ke `29-profil-saya.png`, lalu dispose.

- [ ] **Step 6: Jalankan dan verifikasi**

```powershell
$cp = "target\classes;" + (Get-Content "$env:TEMP\opencode\laporan-f\cp.txt" -Raw).Trim()
java -cp "$env:TEMP\opencode\laporan-f;$cp" view.ProbeFShots reports
Get-ChildItem laporan\screenshots\*.png | Measure-Object
```

Expected: `OK reports`, total 29 PNG.

- [ ] **Step 7: Cek isi tabel dan grafik**

Baca `20`-`29`; pastikan setiap tabel laporan punya baris, grafik punya
data, dan dialog profil tampil penuh.

**DoD Task 4:**
- [ ] Total 29 screenshot.
- [ ] Semua laporan berisi data.
- [ ] Grafik tidak kosong.
- [ ] DB tetap 2/80/785/36/20.

---

### Task 5: Naskah 29 subbagian

**Files:**
- Create: `C:\Users\alvin\AppData\Local\Temp\opencode\laporan-f\content.py`
- Create: `C:\Users\alvin\AppData\Local\Temp\opencode\laporan-f\test_content.py`

**Interfaces:**
- Produces:

```python
SECTIONS = [
    {
        "number": 1,
        "title": "Tampilan Splash",
        "paragraphs": ["...", "..."],
        "image": "01-splash.png",
        "caption": "Gambar 4.1 Splash",
        "source": "Sumber : Dokumen Pribadi (2026)",
        "image_width_cm": 11.0,
    },
    # ... 29 item
]
```

- [ ] **Step 1: Tulis 29 subbagian**

Gunakan daftar dari spec. Setiap subbagian:

- 1-2 paragraf; setiap paragraf 2-4 kalimat.
- Menjelaskan fungsi layar, komponen yang terlihat, dan alur.
- Menyebut label tombol/field yang benar.
- Menyebut role admin bila relevan.
- Tidak mengarang fitur atau angka yang tidak terlihat.

Contoh gaya untuk Login:

> Pada tampilan ini, pengguna memasukkan username dan password sesuai
> dengan data yang tersimpan pada basis data. Jika username dan password
> yang dimasukkan benar, tombol MASUK akan membuka menu utama. Apabila
> data yang dimasukkan tidak sesuai, sistem menampilkan pesan kesalahan
> dan pengguna tetap berada pada halaman login.

- [ ] **Step 2: Tulis test konten**

`test_content.py` memeriksa:

```python
import os
from content import SECTIONS

EXPECTED = [
    "Tampilan Splash", "Tampilan Login", "Tampilan Register",
    "Tampilan Menu Utama", "Tampilan Daftar Buku",
    "Tampilan Daftar Kategori", "Tampilan Daftar Penerbit",
    "Tampilan Daftar Supplier", "Tampilan Daftar ATK",
    "Tampilan Daftar User", "Tampilan Penjualan (POS)",
    "Tampilan Struk Penjualan", "Tampilan Input Pembelian",
    "Tampilan Riwayat Faktur Pembelian", "Tampilan Faktur Pembelian",
    "Tampilan Input Retur", "Tampilan Riwayat Retur",
    "Tampilan Struk Retur", "Tampilan Riwayat Nota",
    "Tampilan Laporan Penjualan", "Tampilan Laporan Laba Kotor",
    "Tampilan Laporan Pendapatan", "Tampilan Laporan Pembelian",
    "Tampilan Laporan Pengadaan Supplier",
    "Tampilan Laporan Retur Penjualan",
    "Tampilan Laporan Data Master Barang (Buku)",
    "Tampilan Laporan Data Master Barang (ATK)",
    "Tampilan Grafik Laporan Penjualan", "Tampilan Profil Saya",
]

def main():
    assert len(SECTIONS) == 29
    assert [s["title"] for s in SECTIONS] == EXPECTED
    for i, s in enumerate(SECTIONS, 1):
        assert s["number"] == i
        assert s["caption"].startswith(f"Gambar 4.{i} ")
        assert s["source"] == "Sumber : Dokumen Pribadi (2026)"
        assert 1 <= len(s["paragraphs"]) <= 2
        words = sum(len(p.split()) for p in s["paragraphs"])
        assert 30 <= words <= 180, (i, words)
        assert os.path.exists(os.path.join(
            r"E:\Sistem-Informasi-Manajemen-Toko-Buku\laporan\screenshots",
            s["image"]))
    print("CONTENT-OK")

if __name__ == "__main__":
    main()
```

- [ ] **Step 3: Jalankan test konten**

```powershell
python "$env:TEMP\opencode\laporan-f\test_content.py"
```

Expected: `CONTENT-OK`.

- [ ] **Step 4: Review bahasa**

Baca ulang seluruh naskah. Periksa:

- Tidak ada placeholder `TODO`, `TBD`, atau `...`.
- Tidak ada frasa promosi atau pengulangan berlebihan.
- Label tombol sesuai aplikasi.
- Tidak ada klaim fitur yang tidak ada.

**DoD Task 5:**
- [ ] `CONTENT-OK`.
- [ ] 29 judul sama dengan daftar.
- [ ] 29 caption berurutan, 29 sumber benar.
- [ ] Semua gambar ada.
- [ ] Tidak ada placeholder.

---

### Task 6: Generate DOCX

**Files:**
- Create: `C:\Users\alvin\AppData\Local\Temp\opencode\laporan-f\generate_docx.py`
- Create: `C:\Users\alvin\AppData\Local\Temp\opencode\laporan-f\check_docx.py`
- Output: `laporan/bagian-f-tampilan-layar.docx`

**Interfaces:**
- Consumes: `SECTIONS` dari `content.py`.
- Produces: DOCX dengan 29 gambar dan 29 caption/sumber.

- [ ] **Step 1: Tulis generator DOCX**

Nilai wajib:

```python
from docx import Document
from docx.shared import Cm, Pt
from docx.enum.text import WD_ALIGN_PARAGRAPH
from docx.enum.section import WD_SECTION
from docx.oxml import OxmlElement
from docx.oxml.ns import qn

doc = Document()
sec = doc.sections[0]
sec.page_width = Cm(21)
sec.page_height = Cm(29.7)
sec.left_margin = Cm(4)
sec.right_margin = Cm(3.5)
sec.top_margin = Cm(4)
sec.bottom_margin = Cm(3)
sec.header_distance = Cm(1.5)
sec.footer_distance = Cm(1.5)
```

Style body:

```python
p.paragraph_format.left_indent = Cm(2)
p.paragraph_format.first_line_indent = Cm(1)
p.paragraph_format.line_spacing = 1.5
p.alignment = WD_ALIGN_PARAGRAPH.JUSTIFY
run.font.name = "Times New Roman"
run.font.size = Pt(12)
```

Style heading dan subjudul:

```python
# F. Tampilan Layar
p.paragraph_format.left_indent = Cm(0.63)
p.paragraph_format.line_spacing = 1.5
run.bold = True
run.font.name = "Times New Roman"
run.font.size = Pt(12)

# 1. Tampilan Splash
p.paragraph_format.left_indent = Cm(1.27)
p.paragraph_format.space_before = Pt(12)
p.paragraph_format.line_spacing = 1.5
run.bold = True
```

Gambar, caption, sumber:

```python
pic = p.add_run().add_picture(path, width=Cm(width))
p.alignment = WD_ALIGN_PARAGRAPH.CENTER
p.paragraph_format.left_indent = Cm(2)
p.paragraph_format.keep_with_next = True

cap = doc.add_paragraph()
cap.alignment = WD_ALIGN_PARAGRAPH.CENTER
cap.paragraph_format.left_indent = Cm(2)
cap.paragraph_format.line_spacing = 1.0
cap.paragraph_format.keep_with_next = True
run = cap.add_run(s["caption"])
# TNR 12

src = doc.add_paragraph()
src.alignment = WD_ALIGN_PARAGRAPH.CENTER
src.paragraph_format.left_indent = Cm(2)
src.paragraph_format.line_spacing = 1.0
src.paragraph_format.space_after = Pt(12)
run = src.add_run(s["source"])
# TNR 12
```

Nomor halaman di header:

```python
header = sec.header
hp = header.paragraphs[0]
hp.alignment = WD_ALIGN_PARAGRAPH.RIGHT
run = hp.add_run()
fld1 = OxmlElement("w:fldChar"); fld1.set(qn("w:fldCharType"), "begin")
instr = OxmlElement("w:instrText"); instr.set(qn("xml:space"), "preserve")
instr.text = " PAGE "
fld2 = OxmlElement("w:fldChar"); fld2.set(qn("w:fldCharType"), "end")
run._r.append(fld1); run._r.append(instr); run._r.append(fld2)
run.font.name = "Times New Roman"
run.font.size = Pt(11)
```

- [ ] **Step 2: Generate DOCX**

```powershell
python "$env:TEMP\opencode\laporan-f\generate_docx.py"
Get-Item laporan\bagian-f-tampilan-layar.docx | Select-Object FullName,Length
```

Expected: file ada, ukuran lebih dari 1 MB.

- [ ] **Step 3: Tulis dan jalankan check DOCX**

`check_docx.py` memeriksa:

- `doc.sections[0]` width/height dan margins sesuai.
- Paragraf pertama bertext `F. Tampilan Layar`.
- Jumlah `doc.inline_shapes == 29`.
- Semua `caption` dan `source` ada di teks dokumen.
- Run body memakai TNR 12 dan line spacing 1.5.
- Header mengandung `PAGE`.

```powershell
python "$env:TEMP\opencode\laporan-f\check_docx.py"
```

Expected: `DOCX-OK`.

**DoD Task 6:**
- [ ] DOCX ada, > 1 MB.
- [ ] `DOCX-OK`.
- [ ] 29 gambar, 29 caption, 29 sumber.
- [ ] Page setup, font, spasi, dan page field benar.

---

### Task 7: Generate PDF dengan ReportLab

**Files:**
- Create: `C:\Users\alvin\AppData\Local\Temp\opencode\laporan-f\generate_pdf.py`
- Create: `C:\Users\alvin\AppData\Local\Temp\opencode\laporan-f\check_pdf.py`
- Output: `laporan/bagian-f-tampilan-layar.pdf`

**Interfaces:**
- Consumes: `SECTIONS` dari `content.py`.
- Produces: PDF A4 dengan font TNR ter-embed, 29 gambar, caption, sumber,
  dan nomor halaman.

- [ ] **Step 1: Daftarkan font**

```python
from reportlab.pdfbase import pdfmetrics
from reportlab.pdfbase.ttfonts import TTFont
from reportlab.pdfbase.pdfmetrics import registerFontFamily

pdfmetrics.registerFont(TTFont("TimesNewRoman", r"C:\Windows\Fonts\times.ttf"))
pdfmetrics.registerFont(TTFont("TimesNewRoman-Bold", r"C:\Windows\Fonts\timesbd.ttf"))
pdfmetrics.registerFont(TTFont("TimesNewRoman-Italic", r"C:\Windows\Fonts\timesi.ttf"))
pdfmetrics.registerFont(TTFont("TimesNewRoman-BoldItalic", r"C:\Windows\Fonts\timesbi.ttf"))
registerFontFamily(
    "TimesNewRoman",
    normal="TimesNewRoman",
    bold="TimesNewRoman-Bold",
    italic="TimesNewRoman-Italic",
    boldItalic="TimesNewRoman-BoldItalic",
)
```

- [ ] **Step 2: Tulis style dan page template**

Nilai wajib:

```python
from reportlab.lib.pagesizes import A4
from reportlab.lib.enums import TA_JUSTIFY, TA_CENTER
from reportlab.lib.styles import ParagraphStyle
from reportlab.lib.units import cm

BODY = ParagraphStyle(
    "Body", fontName="TimesNewRoman", fontSize=12, leading=20.7,
    alignment=TA_JUSTIFY, leftIndent=56.7, firstLineIndent=28.35,
    spaceBefore=0, spaceAfter=0,
)
HEADING = ParagraphStyle(
    "Heading", fontName="TimesNewRoman-Bold", fontSize=12, leading=20.7,
    leftIndent=18, spaceBefore=0, spaceAfter=0,
)
SUBHEADING = ParagraphStyle(
    "Subheading", fontName="TimesNewRoman-Bold", fontSize=12, leading=20.7,
    leftIndent=36, spaceBefore=12, spaceAfter=0,
)
CAPTION = ParagraphStyle(
    "Caption", fontName="TimesNewRoman", fontSize=12, leading=13.8,
    alignment=TA_CENTER, leftIndent=56.7, spaceBefore=6, spaceAfter=0,
)
SOURCE = ParagraphStyle(
    "Source", fontName="TimesNewRoman", fontSize=12, leading=13.8,
    alignment=TA_CENTER, leftIndent=56.7, spaceAfter=12,
)
```

- [ ] **Step 3: Tulis page number dan gambar**

```python
def on_page(canvas, doc):
    canvas.saveState()
    canvas.setFont("TimesNewRoman", 11)
    canvas.drawRightString(A4[0] - 99.2, A4[1] - 45.6, str(doc.page))
    canvas.restoreState()
```

Gambar, caption, dan sumber dibungkus `KeepTogether`. Gunakan tabel
2 kolom `[56.7, 326.0]` dengan gambar di kolom kedua dan `hAlign="CENTER"`,
tanpa border/padding. Tabel membuat gambar sejajar dengan blok teks 2 cm.
`Image(path, width=width_cm*cm, height=width_cm*cm*h/w)`.

- [ ] **Step 4: Generate PDF**

```powershell
python "$env:TEMP\opencode\laporan-f\generate_pdf.py"
Get-Item laporan\bagian-f-tampilan-layar.pdf | Select-Object FullName,Length
```

Expected: file ada, ukuran lebih dari 1 MB.

- [ ] **Step 5: Tulis dan jalankan check PDF**

`check_pdf.py` memakai `fitz`:

- Ukuran halaman sekitar `595 x 842`.
- Teks `F. Tampilan Layar` ada di halaman 1.
- Caption `Gambar 4.1` sampai `Gambar 4.29` masing-masing muncul.
- `Sumber : Dokumen Pribadi (2026)` muncul 29 kali.
- Jumlah gambar minimal 29.
- Font mengandung `TimesNewRoman` dan ter-embed.
- Nomor halaman 1..N ada di area kanan atas.
- Tidak ada word bbox yang melewati margin kiri/kanan.

```powershell
python "$env:TEMP\opencode\laporan-f\check_pdf.py"
```

Expected: `PDF-OK`.

- [ ] **Step 6: Render dan periksa visual**

Render setiap halaman ke `C:\Users\alvin\AppData\Local\Temp\opencode\laporan-f\preview\page-XX.png`
dengan `fitz` pada 110 DPI. Baca semua halaman dengan tool `read`. Periksa:

- Semua gambar tampil dan tidak terpotong.
- Caption dan sumber menempel pada gambar.
- Tidak ada halaman kosong.
- Tidak ada teks meluber atau tumpang tindih.
- Jarak baris 1,5 dan font TNR konsisten.

**DoD Task 7:**
- [ ] PDF ada, > 1 MB.
- [ ] `PDF-OK`.
- [ ] 29 gambar, 29 caption, 29 sumber.
- [ ] Font TNR ter-embed dan nomor halaman benar.
- [ ] Semua halaman lolos pemeriksaan visual.

---

### Task 8: Verifikasi akhir dan handoff

**Files:**
- Verify: semua output di `laporan/`
- Verify: `.gitignore`, spec, plan

**Interfaces:**
- Consumes: hasil Task 1-7.
- Produces: laporan akhir dengan path, ukuran file, jumlah halaman, dan
  catatan deviasi.

- [ ] **Step 1: Bandingkan isi DOCX dan PDF**

Ekstrak teks dari DOCX (python-docx) dan PDF (fitz), lalu bandingkan:

- 29 judul subbagian sama.
- 29 caption sama.
- 29 sumber sama.
- Urutan sama.

Expected: `CONTENT-MATCH`.

- [ ] **Step 2: Verifikasi screenshot**

```powershell
Get-ChildItem laporan\screenshots\*.png | Measure-Object
python -c "from PIL import Image; import glob; [print(p, Image.open(p).size) for p in sorted(glob.glob(r'laporan\screenshots\*.png'))]"
```

Expected: 29 file; layar penuh lebar 1366 dengan tinggi 650-720; splash
900x560; dialog lebih kecil tetapi utuh.

- [ ] **Step 3: Verifikasi database dan repo**

```powershell
& 'C:\xampp\mysql\bin\mysql.exe' -u root db_toko_buku -N -e "SELECT COUNT(*) FROM users; SELECT COUNT(*) FROM buku; SELECT COUNT(*) FROM penjualan; SELECT COUNT(*) FROM pembelian; SELECT COUNT(*) FROM retur;"
git status --short
git check-ignore laporan\bagian-f-tampilan-layar.docx
```

Expected: `2`, `80`, `785`, `36`, `20`; hanya file yang disengaja yang
berubah; path DOCX ter-ignore.

- [ ] **Step 4: Cek tidak ada script di repo**

```powershell
git status --short
Get-ChildItem laporan -Recurse | Select-Object FullName,Length
```

Expected: tidak ada `ProbeFShots.java`, `content.py`, atau generator di
repo; `laporan/` hanya berisi DOCX, PDF, dan screenshot.

- [ ] **Step 5: Laporkan hasil**

Laporkan:

- Path DOCX dan PDF.
- Ukuran kedua file.
- Jumlah halaman DOCX/PDF (dari check PDF).
- Jumlah screenshot dan resolusi.
- Hasil `CONTENT-MATCH`, `DOCX-OK`, `PDF-OK`.
- Status database dan git.
- Deviasi yang ditemukan beserta alasannya.

**DoD Task 8:**
- [ ] `CONTENT-MATCH`, semua verifikasi lolos.
- [ ] DB tidak berubah.
- [ ] Repo bersih dari file sementara.
- [ ] Laporan akhir diberikan ke pengguna.

---

## Catatan Eksekusi

- Jangan menekan tombol simpan, hapus, bayar, atau cetak saat probe.
- Jika sebuah form belum memuat data setelah 1,2 detik, tunggu 2 detik dan
  cek jumlah baris tabel sebelum capture.
- Jika ada dialog tak terduga (misalnya error koneksi), tutup dialog,
  perbaiki penyebabnya, dan ulangi capture; jangan menyimpan screenshot
  error ke output final.
- Jika font Times New Roman tidak ditemukan, hentikan dan laporkan; jangan
  memakai font pengganti.
- Jika ReportLab dan DOCX menghasilkan jumlah halaman berbeda 1-2 halaman,
  itu dapat diterima selama isi, urutan, dan format visual konsisten.
- Semua script probe/generator berada di temp dan tidak boleh di-commit.
