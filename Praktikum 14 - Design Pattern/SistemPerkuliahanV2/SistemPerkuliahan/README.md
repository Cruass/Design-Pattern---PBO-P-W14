# Sistem Informasi Perkuliahan — Contoh Penerapan Design Pattern

Mini project Java yang menerapkan lima design pattern GoF:

| Pattern | Kategori | Kelas |
|---|---|---|
| Singleton | Creational | `singleton/DatabaseAkademik` |
| Adapter | Structural | `adapter/LayananNilai` (Target), `adapter/SistemNilaiLama` (Adaptee), `adapter/NilaiLamaAdapter` (Adapter) |
| Observer | Behavioral | `observer/KelasKuliah` (Subject), `observer/PengamatKelas` (Observer), `observer/NotifikasiMahasiswa`, `observer/NotifikasiDosenWali`, `observer/LogAkademik` (Concrete Observer) |
| Strategy (baru) | Behavioral | `strategy/SkalaPenilaian` (Strategy), `strategy/SkalaStandar`, `strategy/SkalaKetat` (Concrete Strategy), dipakai oleh `adapter/NilaiLamaAdapter` (Context) |
| Facade (baru) | Structural | `facade/LayananKHS` |

## Struktur folder

```
SistemPerkuliahan/
├── README.md
└── src/
    └── perkuliahan/
        ├── Main.java
        ├── model/
        │   ├── Mahasiswa.java
        │   └── MataKuliah.java
        ├── singleton/
        │   └── DatabaseAkademik.java
        ├── strategy/
        │   ├── SkalaPenilaian.java
        │   ├── SkalaStandar.java
        │   └── SkalaKetat.java
        ├── facade/
        │   └── LayananKHS.java
        ├── adapter/
        │   ├── LayananNilai.java
        │   ├── SistemNilaiLama.java
        │   └── NilaiLamaAdapter.java
        └── observer/
            ├── PengamatKelas.java
            ├── KelasKuliah.java
            ├── NotifikasiMahasiswa.java
            ├── NotifikasiDosenWali.java
            └── LogAkademik.java
```

## Cara menjalankan (Java 11+)

Dari folder `SistemPerkuliahan`:

**Linux / macOS**
```bash
javac -d bin $(find src -name "*.java")
java -cp bin perkuliahan.Main
```

**Windows (Command Prompt)**
```bat
dir /s /b src\*.java > sources.txt
javac -d bin @sources.txt
java -cp bin perkuliahan.Main
```

Atau buka folder ini di IntelliJ IDEA / NetBeans / VS Code, tandai `src` sebagai *source root*, lalu jalankan `perkuliahan.Main`.
