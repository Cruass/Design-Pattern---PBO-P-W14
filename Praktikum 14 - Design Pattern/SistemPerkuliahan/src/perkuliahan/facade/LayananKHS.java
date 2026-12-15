package perkuliahan.facade;

import perkuliahan.adapter.LayananNilai;
import perkuliahan.model.Mahasiswa;
import perkuliahan.model.MataKuliah;
import perkuliahan.singleton.DatabaseAkademik;

/**
 * FACADE PATTERN - Facade
 *
 * Problem : Untuk mencetak KHS, klien harus mengurus sendiri banyak hal:
 *           mengambil data dari DatabaseAkademik, memanggil LayananNilai
 *           untuk tiap mata kuliah, lalu menghitung IPS. Kodenya panjang
 *           dan akan terulang di setiap tempat yang butuh KHS.
 * Solution: LayananKHS menjadi "pintu depan" yang sederhana. Klien cukup
 *           memanggil cetakKHS(nim), sedangkan proses di baliknya
 *           disembunyikan di dalam class ini.
 */
public class LayananKHS {

    private final DatabaseAkademik database;
    private final LayananNilai layananNilai;

    public LayananKHS(DatabaseAkademik database, LayananNilai layananNilai) {
        this.database = database;
        this.layananNilai = layananNilai;
    }

    /** Menghitung IPS dari semua mata kuliah yang ada di database. */
    public double hitungIPS(String nim) {
        double totalMutu = 0;
        int totalSks = 0;
        for (MataKuliah mk : database.getSemuaMataKuliah()) {
            totalMutu += layananNilai.getBobot(nim, mk.getKode()) * mk.getSks();
            totalSks += mk.getSks();
        }
        return totalSks == 0 ? 0 : totalMutu / totalSks;
    }

    /** FITUR BARU: predikat berdasarkan IPS. */
    public String getPredikat(double ips) {
        if (ips >= 3.5) return "Sangat Memuaskan";
        if (ips >= 3.0) return "Memuaskan";
        if (ips >= 2.0) return "Cukup";
        return "Kurang";
    }

    /** Mencetak KHS lengkap satu mahasiswa dalam satu panggilan. */
    public void cetakKHS(String nim) {
        Mahasiswa m = database.getMahasiswa(nim);
        if (m == null) {
            System.out.println("Mahasiswa dengan NIM " + nim + " tidak ditemukan.");
            return;
        }

        System.out.println("KHS " + m.getNama() + " (" + nim + ") - "
                + database.getTahunAjaran());
        for (MataKuliah mk : database.getSemuaMataKuliah()) {
            String huruf = layananNilai.getNilaiHuruf(nim, mk.getKode());
            double bobot = layananNilai.getBobot(nim, mk.getKode());
            System.out.printf("  %-32s %d SKS  %s (%.1f)%n",
                    mk.getNama(), mk.getSks(), huruf, bobot);
        }
        double ips = hitungIPS(nim);
        System.out.printf("  IPS = %.2f  (%s)%n", ips, getPredikat(ips));
    }

    /** FITUR BARU: cetak KHS semua mahasiswa sekaligus. */
    public void cetakKHSSemua() {
        for (Mahasiswa m : database.getSemuaMahasiswa()) {
            cetakKHS(m.getNim());
        }
    }
}
