package perkuliahan.observer;

import perkuliahan.singleton.DatabaseAkademik;

/**
 * OBSERVER PATTERN - Concrete Observer
 *
 * Mencatat setiap perubahan kelas ke log akademik.
 * Catatan: memanggil DatabaseAkademik.getInstance() langsung adalah contoh
 * konsekuensi Singleton (ketergantungan tersembunyi, sulit di-unit test).
 */
public class LogAkademik implements PengamatKelas {

    @Override
    public void update(String kodeKelas, String pesan) {
        String tahun = DatabaseAkademik.getInstance().getTahunAjaran();
        System.out.println("  [LOG " + tahun + "] " + kodeKelas + " -> " + pesan);
    }
}
