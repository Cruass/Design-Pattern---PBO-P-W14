package perkuliahan.strategy;

/**
 * STRATEGY PATTERN - Concrete Strategy
 *
 * Skala penilaian ketat: A >= 90, B >= 80, C >= 70, D >= 60.
 * Batas nilainya lebih tinggi daripada skala standar.
 */
public class SkalaKetat implements SkalaPenilaian {

    @Override
    public String getNamaSkala() {
        return "Ketat";
    }

    @Override
    public String konversiHuruf(int angka) {
        if (angka >= 90) return "A";
        if (angka >= 80) return "B";
        if (angka >= 70) return "C";
        if (angka >= 60) return "D";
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
