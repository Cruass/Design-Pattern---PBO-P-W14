package perkuliahan.strategy;

public interface SkalaPenilaian {

    String getNamaSkala();

    String konversiHuruf(int angka);

    double konversiBobot(String huruf);
}
