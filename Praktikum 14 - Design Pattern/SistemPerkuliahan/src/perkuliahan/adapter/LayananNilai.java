package perkuliahan.adapter;

/**
 * ADAPTER PATTERN - Target
 *
 * Interface yang diharapkan oleh sistem baru (modul KHS).
 */
public interface LayananNilai {
    String getNilaiHuruf(String nim, String kodeMk);
    double getBobot(String nim, String kodeMk);
}
