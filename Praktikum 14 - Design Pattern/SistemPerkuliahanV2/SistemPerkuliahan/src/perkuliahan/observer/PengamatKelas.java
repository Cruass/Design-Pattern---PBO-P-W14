package perkuliahan.observer;

/**
 * OBSERVER PATTERN - Observer (interface)
 *
 * Semua pihak yang ingin menerima kabar dari KelasKuliah
 * harus mengimplementasikan interface ini.
 */
public interface PengamatKelas {
    void update(String kodeKelas, String pesan);
}
