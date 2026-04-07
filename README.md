# 📱 Tugas Week 5 - Simple Notes App with Jetpack Compose

## 👤 Identitas Mahasiswa

* **Nama** : Muharyan Syaifullah
* **NIM**  : 123140045

---

## 📌 Deskripsi Aplikasi

Aplikasi ini merupakan aplikasi **catatan sederhana (Notes App)** yang dibangun menggunakan **Jetpack Compose**.
Aplikasi ini mendemonstrasikan implementasi:

* Navigation Compose
* Arsitektur MVVM
* State management menggunakan ViewModel
* Operasi CRUD (Create, Read, Update, Delete)

---

## 🚀 Fitur Utama

* **📝 Daftar Catatan**

  * Menampilkan semua catatan dalam bentuk card

* **➕ Tambah Catatan**

  * Form untuk menambahkan catatan baru

* **📄 Detail Catatan**

  * Menampilkan isi lengkap catatan berdasarkan `noteId`

* **✏️ Edit Catatan**

  * Mengubah judul dan isi catatan

* **🗑️ Hapus Catatan**

  * Dilengkapi dialog konfirmasi

* **❤️ Sistem Favorit**

  * Menandai catatan sebagai favorit
  * Ditampilkan di halaman Favorites

* **🔻 Bottom Navigation**

  * Notes
  * Favorites
  * Profile

* **🔄 Navigation & Argument**

  * Menggunakan `NavHost` dan `NavController`
  * Passing data antar screen (`noteId`)

---

## 🛠️ Tech Stack

* **Bahasa**: Kotlin
* **UI Framework**: Jetpack Compose (Material 3)
* **Arsitektur**: MVVM
* **Navigasi**: Navigation Compose
* **State Management**: ViewModel

---

## 📂 Struktur Project

```plaintext
com.example.tugasweek5
│
├── components
│   └── BottomBar.kt
│
├── navigation
│   ├── AppNavigation.kt
│   └── Screen.kt
│
├── screens
│   ├── NotesScreen.kt
│   ├── NoteDetailScreen.kt
│   ├── AddNoteScreen.kt
│   ├── EditNoteScreen.kt
│   ├── FavoritesScreen.kt
│   └── ProfileScreen.kt
│
└── MainActivity.kt
```

---

## 📱 Tampilan Layar

1. **Notes Screen**

   * Menampilkan daftar catatan

2. **Favorites Screen**

   * Menampilkan catatan favorit

3. **Detail Screen**

   * Menampilkan detail catatan + aksi edit/hapus/favorit

4. **Add/Edit Screen**

   * Form input catatan

5. **Profile Screen**

   * Halaman profil sederhana

---

## ▶️ Cara Menjalankan Aplikasi

1. Clone repository:

```bash
git clone https://github.com/MuharyanSyaifullah/Tugasweek5.git
```

2. Buka project di Android Studio

3. Jalankan emulator / hubungkan device

4. Klik tombol **Run ▶️**

---

## 🧪 Pengujian Aplikasi

Checklist fitur:

* ✅ Bottom Navigation berjalan
* ✅ Navigasi antar screen berhasil
* ✅ Passing argument (`noteId`) berhasil
* ✅ CRUD (Tambah, Edit, Hapus) berjalan
* ✅ Favorit berfungsi
* ✅ Tidak crash saat navigasi

---

## 📎 Repository GitHub

🔗 https://github.com/MuharyanSyaifullah/Tugasweek5

---

## 📌 Kesimpulan

Aplikasi berhasil mengimplementasikan:

* Navigation Compose
* Arsitektur MVVM
* CRUD sederhana
* Sistem favorit

Aplikasi ini memenuhi requirement tugas Week 5 pada mata kuliah Mobile Programming.

---

✨ Dibuat oleh Muharyan Syaifullah
