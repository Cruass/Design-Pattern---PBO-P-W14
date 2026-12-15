package perkuliahan.singleton;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

import perkuliahan.model.Mahasiswa;
import perkuliahan.model.MataKuliah;

/**
 * SINGLETON PATTERN
 *
 * Problem : Modul KRS, Nilai, dan Jadwal harus memakai SATU sumber data
 *           mahasiswa dan mata kuliah. Jika setiap modul membuat database
 *           sendiri, datanya bisa tidak sinkron.
 * Solution: Constructor dibuat private, dan satu-satunya instance
 *           diambil lewat method static getInstance().
 */
public class DatabaseAkademik {

    private static DatabaseAkademik instance;   // satu-satunya instance

    private final Map<String, Mahasiswa> mahasiswa = new LinkedHashMap<>();
    private final Map<String, MataKuliah> mataKuliah = new LinkedHashMap<>();
    private final String tahunAjaran = "2026/2027 Ganjil";

    private DatabaseAkademik() {                 
        System.out.println("[Singleton] Koneksi DatabaseAkademik dibuat (hanya sekali).");
    }

    public static synchronized DatabaseAkademik getInstance() {
        if (instance == null) {
            instance = new DatabaseAkademik();
        }
        return instance;
    }

    public void tambahMahasiswa(Mahasiswa m)     { mahasiswa.put(m.getNim(), m); }
    public void tambahMataKuliah(MataKuliah mk)  { mataKuliah.put(mk.getKode(), mk); }
    public Mahasiswa getMahasiswa(String nim)    { return mahasiswa.get(nim); }
    public MataKuliah getMataKuliah(String kode) { return mataKuliah.get(kode); }
    public String getTahunAjaran()               { return tahunAjaran; }

    public Collection<Mahasiswa> getSemuaMahasiswa() {
        return Collections.unmodifiableCollection(mahasiswa.values());
    }

    public Collection<MataKuliah> getSemuaMataKuliah() {
        return Collections.unmodifiableCollection(mataKuliah.values());
    }
}
