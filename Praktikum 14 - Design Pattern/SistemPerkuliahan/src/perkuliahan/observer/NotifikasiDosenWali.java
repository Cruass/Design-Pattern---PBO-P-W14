package perkuliahan.observer;

/**
 * OBSERVER PATTERN - Concrete Observer
 *
 * Mengirim notifikasi (simulasi WhatsApp) ke dosen wali.
 */
public class NotifikasiDosenWali implements PengamatKelas {

    private final String namaDosen;

    public NotifikasiDosenWali(String namaDosen) {
        this.namaDosen = namaDosen;
    }

    @Override
    public void update(String kodeKelas, String pesan) {
        System.out.println("  [WA ke " + namaDosen + "] Info kelas " + kodeKelas + ": " + pesan);
    }
}
