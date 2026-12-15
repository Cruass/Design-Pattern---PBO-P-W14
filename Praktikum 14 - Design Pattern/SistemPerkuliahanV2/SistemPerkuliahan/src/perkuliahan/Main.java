package perkuliahan;

import java.util.List;

import perkuliahan.adapter.LayananNilai;
import perkuliahan.adapter.NilaiLamaAdapter;
import perkuliahan.adapter.SistemNilaiLama;
import perkuliahan.facade.LayananKHS;
import perkuliahan.model.Mahasiswa;
import perkuliahan.model.MataKuliah;
import perkuliahan.observer.KelasKuliah;
import perkuliahan.observer.LogAkademik;
import perkuliahan.observer.NotifikasiDosenWali;
import perkuliahan.observer.NotifikasiMahasiswa;
import perkuliahan.singleton.DatabaseAkademik;
import perkuliahan.strategy.SkalaKetat;
import perkuliahan.strategy.SkalaStandar;


public class Main {

    public static void main(String[] args) {

        System.out.println("=== 1. SINGLETON: DatabaseAkademik ===");
        DatabaseAkademik db1 = DatabaseAkademik.getInstance();
        DatabaseAkademik db2 = DatabaseAkademik.getInstance();   
        System.out.println("db1 == db2 ? " + (db1 == db2));

        db1.tambahMahasiswa(new Mahasiswa("2201001", "Rayhan"));
        db1.tambahMahasiswa(new Mahasiswa("2201002", "Aisy"));
        db1.tambahMataKuliah(new MataKuliah("IF201", "Pemrograman Berorientasi Objek", 3));
        db1.tambahMataKuliah(new MataKuliah("IF202", "Basis Data", 3));
        System.out.println("Dibaca dari db2: " + db2.getMahasiswa("2201002").getNama());

        System.out.println("\n=== 2. ADAPTER: Sistem Nilai Lama -> KHS ===");
        NilaiLamaAdapter adapter = new NilaiLamaAdapter(new SistemNilaiLama());
        LayananNilai layananNilai = adapter;

        for (String nim : List.of("2201001", "2201002")) {
            Mahasiswa m = db1.getMahasiswa(nim);
            double totalMutu = 0;
            int totalSks = 0;
            System.out.println("KHS " + m.getNama() + " (" + nim + ")");

            for (String kode : List.of("IF201", "IF202")) {
                MataKuliah mk = db1.getMataKuliah(kode);
                String huruf = layananNilai.getNilaiHuruf(nim, kode);
                double bobot = layananNilai.getBobot(nim, kode);
                totalMutu += bobot * mk.getSks();
                totalSks += mk.getSks();
                System.out.printf("  %-32s %d SKS  %s (%.1f)%n", mk.getNama(), mk.getSks(), huruf, bobot);
            }
            System.out.printf("  IPS = %.2f%n", totalMutu / totalSks);
        }

        System.out.println("\n=== 3. OBSERVER: Notifikasi Kelas ===");
        KelasKuliah kelasPBO = new KelasKuliah("IF201-A", "Senin 08:00");
        NotifikasiMahasiswa Rayhan = new NotifikasiMahasiswa(db1.getMahasiswa("2201001"));
        NotifikasiMahasiswa Aisy = new NotifikasiMahasiswa(db1.getMahasiswa("2201002"));

        kelasPBO.attach(Rayhan);
        kelasPBO.attach(Aisy);
        kelasPBO.attach(new NotifikasiDosenWali("Dr. Budi"));
        kelasPBO.attach(new LogAkademik());

        System.out.println("> Dosen mengubah jadwal:");
        kelasPBO.ubahJadwal("Rabu 13:00");

        System.out.println("> Aisy mengundurkan diri (detach), lalu nilai diumumkan:");
        kelasPBO.detach(Aisy);
        kelasPBO.umumkanNilai();

        System.out.println("\n=== 4. STRATEGY: Skala Penilaian ===");
        String nim = "2201001";
        for (String kode : List.of("IF201", "IF202")) {
            adapter.setSkala(new SkalaStandar());
            String hurufStandar = layananNilai.getNilaiHuruf(nim, kode);
            adapter.setSkala(new SkalaKetat());
            String hurufKetat = layananNilai.getNilaiHuruf(nim, kode);
            System.out.println("Rayhan, " + db1.getMataKuliah(kode).getNama()
                    + " -> Standar: " + hurufStandar + ", Ketat: " + hurufKetat);
        }

        System.out.println("\n=== 5. FACADE: Cetak KHS dengan satu panggilan ===");
        LayananKHS layananKHS = new LayananKHS(db1, layananNilai);

        adapter.setSkala(new SkalaStandar());
        System.out.println("> Skala " + adapter.getSkala().getNamaSkala() + ":");
        layananKHS.cetakKHSSemua();

        adapter.setSkala(new SkalaKetat());
        System.out.println("> Skala " + adapter.getSkala().getNamaSkala() + ":");
        layananKHS.cetakKHS("2201001");
    }
}
