# Kamus Mini (Inggris - Indonesia)

Aplikasi GUI Java (Swing) untuk mencari terjemahan kata, memakai `java.util.HashMap`.

## Anggota Kelompok
- Ebby (202510370110068)

## Cara Menjalankan
    javac KamusMini.java
    java KamusMini

## Fitur
- Lebih dari 100 kosakata Inggris - Indonesia.
- Cari arti kata lewat tombol **Terjemahkan** atau tombol Enter.
- Huruf besar/kecil dan spasi di awal/akhir diabaikan.
- Jika `get(k)` bernilai `null`, muncul peringatan "Kata tidak ada di kamus" (`KataTidakAdaException`).
- Peringatan jika input masih kosong.

## Screenshot
### Tampilan awal
![Tampilan awal](screenshot/awal.png)

### Kata ditemukan
![Kata ditemukan](screenshot/ditemukan.png)

### Kata tidak ditemukan
![Kata tidak ada](screenshot/tidak-ada.png)
