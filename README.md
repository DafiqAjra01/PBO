# PBO - Pemrograman Berorientasi Objek

**Nama :** Muhammad Dafiq Rabbani Azrz 
**NIM :** 2025081242
**Kelas :** PBO CROO1

Repositori ini memuat tugas dan live coding mata kuliah PBO. Setiap folder `pertX` memiliki `Readme.md` yang menjelaskan materi dan implementasinya. Project individu yang dikembangkan adalah **Sistem Pemesanan Tiket Bioskop**.

## Struktur Folder

| Folder | Isi |
|---|---|
| `pert1` | Quiz: tipe data, variabel, dan expression (luas dan keliling) |
| `pert2` | Quiz: soal dari dosen |
| `pert3` | Quiz: control statement |
| `pert4` | Project bioskop: function and parameter |
| `pert5` | Project bioskop: encapsulation (concept) |
| `pert6` | Project bioskop: encapsulation, dipecah per class |
| `pert7` | Project bioskop: memory management |
| `pert8` | Quiz: inheritance |
| `pert9` | Project bioskop: inheritance |
| `sistemBioskop` | Project akhir (versi terakhir, sama dengan `pert9`) |

## Cara Menjalankan

Folder quiz (`pert1`-`pert3`, `pert8`) dijalankan per file, misalnya:

```bash
javac -d out *.java
java -cp out LuasSegitiga
```

Folder project (`pert6`, `pert7`, `pert9`, `sistemBioskop`):

```bash
javac -d out *.java
java -cp out pbo_java.project_individu.Bioskop
```

Khusus `pert4` dan `pert5`, class utamanya `Bioskopp` (dua p).
