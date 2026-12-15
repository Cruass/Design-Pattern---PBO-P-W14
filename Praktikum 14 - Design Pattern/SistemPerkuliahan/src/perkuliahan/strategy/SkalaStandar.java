package perkuliahan.strategy;

/**
 * STRATEGY PATTERN - Concrete Strategy
 *
 * Skala penilaian standar: A >= 85, B >= 75, C >= 60, D >= 50.
 * Aturannya sama dengan yang sebelumnya tertulis langsung di NilaiLamaAdapter.
 */
public class SkalaStandar implements SkalaPenilaian {

    @Override
    public String getNamaSkala() {
        return "Standar";
    }

    @Override
    public String konversiHuruf(int angka) {
        if (angka >= 85) return "A";
        if (angka >= 75) return "B";
        if (angka >= 60) return "C";
        if (angka >= 50) return "D";
        return "E";
    }

    @Override
    public double konversiBobot(String huruf) {
        switch (huruf) {
            case "A": return 4.0;
            case "B": return 3.0;
            case "C": return 2.0;
            case "D": return 1.0;
            default:  return 0.0;
        }
    }
}
