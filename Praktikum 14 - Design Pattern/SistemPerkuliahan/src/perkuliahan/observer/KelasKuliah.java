package perkuliahan.observer;

import java.util.ArrayList;
import java.util.List;

/**
 * OBSERVER PATTERN - Subject
 *
 * Problem : Saat dosen mengubah jadwal atau mengumumkan nilai, mahasiswa,
 *           dosen wali, dan log akademik harus diberi tahu, tetapi kelas
 *           tidak boleh terikat langsung ke setiap penerima.
 * Solution: KelasKuliah menyimpan daftar PengamatKelas dan memanggil
 *           update() milik semuanya setiap kali ada perubahan.
 */
public class KelasKuliah {

    private final String kodeKelas;
    private final List<PengamatKelas> pengamat = new ArrayList<>();
    private String jadwal;

    public KelasKuliah(String kodeKelas, String jadwal) {
        this.kodeKelas = kodeKelas;
        this.jadwal = jadwal;
    }

    public void attach(PengamatKelas p) { pengamat.add(p); }
    public void detach(PengamatKelas p) { pengamat.remove(p); }

    private void notifyPengamat(String pesan) {
        for (PengamatKelas p : pengamat) {
            p.update(kodeKelas, pesan);
        }
    }

    public void ubahJadwal(String jadwalBaru) {
        String lama = jadwal;
        jadwal = jadwalBaru;
        notifyPengamat("Jadwal berubah dari " + lama + " menjadi " + jadwalBaru);
    }

    public void umumkanNilai() {
        notifyPengamat("Nilai akhir sudah dapat dilihat di portal");
    }

    public String getJadwal() { return jadwal; }
}
