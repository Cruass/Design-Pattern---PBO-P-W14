package perkuliahan.observer;

import perkuliahan.model.Mahasiswa;

/**
 * OBSERVER PATTERN - Concrete Observer
 *
 * Mengirim notifikasi (simulasi email) ke mahasiswa peserta kelas.
 */
public class NotifikasiMahasiswa implements PengamatKelas {

    private final Mahasiswa mahasiswa;

    public NotifikasiMahasiswa(Mahasiswa mahasiswa) {
        this.mahasiswa = mahasiswa;
    }

    @Override
    public void update(String kodeKelas, String pesan) {
        System.out.println("  [Email ke " + mahasiswa.getNama() + "] " + kodeKelas + ": " + pesan);
    }
}
