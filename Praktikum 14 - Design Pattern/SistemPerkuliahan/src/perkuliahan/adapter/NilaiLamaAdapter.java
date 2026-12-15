package perkuliahan.adapter;

/**
 * ADAPTER PATTERN - Adapter
 *
 * Problem : Sistem baru butuh nilai huruf (A-E) dan bobot (4.0-0.0),
 *           sedangkan sistem lama hanya memberi angka 0-100 dalam
 *           format teks. Kode sistem lama tidak boleh diubah.
 * Solution: Adapter mengimplementasikan interface LayananNilai (Target)
 *           dan menerjemahkan data dari SistemNilaiLama (Adaptee).
 */
public class NilaiLamaAdapter implements LayananNilai {

    private final SistemNilaiLama sistemLama;

    public NilaiLamaAdapter(SistemNilaiLama sistemLama) {
        this.sistemLama = sistemLama;
    }

    private int ambilAngka(String nim, String kodeMk) {
        String raw = sistemLama.ambilDataMentah(nim, kodeMk);
        return raw == null ? 0 : Integer.parseInt(raw.split(";")[2]);
    }

    @Override
    public String getNilaiHuruf(String nim, String kodeMk) {
        int n = ambilAngka(nim, kodeMk);
        if (n >= 85) return "A";
        if (n >= 75) return "B";
        if (n >= 60) return "C";
        if (n >= 50) return "D";
        return "E";
    }

    @Override
    public double getBobot(String nim, String kodeMk) {
        switch (getNilaiHuruf(nim, kodeMk)) {
            case "A": return 4.0;
            case "B": return 3.0;
            case "C": return 2.0;
            case "D": return 1.0;
            default:  return 0.0;
        }
    }
}
