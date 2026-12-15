package perkuliahan.model;

/**
 * Model data mata kuliah.
 */
public class MataKuliah {
    private final String kode;
    private final String nama;
    private final int sks;

    public MataKuliah(String kode, String nama, int sks) {
        this.kode = kode;
        this.nama = nama;
        this.sks = sks;
    }

    public String getKode() { return kode; }
    public String getNama() { return nama; }
    public int getSks()     { return sks; }
}
