# PBO - Pemrograman Berorientasi Objek

**Nama :** Muhammad Dafiq Rabbani Azra  
**NIM :** 2025081242  
**Kelas :** PBO CROO1

Folder ini memuat project mata kuliah PBO pertemuan 9. Project yang dikembangkan adalah **Sistem Pendataan Game**, program berbasis console untuk menambah, melihat, dan mengubah status game (maksimal 10 game).

## Struktur File

| File | Isi |
|---|---|
| `projekuy.java` | Class utama: menu dan method pengolahan data game |
| `Game.java` | Superclass: atribut judul dan status |
| `ConsoleGame.java` | Subclass `Game` untuk game console |
| `PCGame.java` | Subclass `Game` untuk game PC |
| `MobileGame.java` | Subclass `Game` untuk game mobile |

## Materi yang Diterapkan

| Materi | Implementasi |
|---|---|
| Encapsulation | Atribut `private` dengan setter dan getter |
| Hierarchical inheritance | `ConsoleGame`, `PCGame`, dan `MobileGame` mewarisi `Game` |
| Method overriding | `getJenisGame()` di setiap subclass |
| Function and parameter | Parameter berupa nilai `int`, objek, dan array |
| Array of object | `Game[]` menyimpan maksimal 10 game |

## Cara Menjalankan

Jalankan dari dalam folder `pertemuan9`:

```bash
javac -d out *.java
java -cp out pertemuan9.projekuy
```
