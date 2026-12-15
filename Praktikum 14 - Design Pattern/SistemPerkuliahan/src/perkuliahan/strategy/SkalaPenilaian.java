package perkuliahan.strategy;

/**
 * STRATEGY PATTERN - Strategy (interface)
 *
 * Aturan untuk mengubah nilai angka (0-100) menjadi nilai huruf dan bobot.
 * Setiap aturan penilaian dibuat sebagai class sendiri yang
 * mengimplementasikan interface ini.
 */
public interface SkalaPenilaian {

    String getNamaSkala();

    String konversiHuruf(int angka);

    double konversiBobot(String huruf);
}
