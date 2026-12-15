package perkuliahan.adapter;

import java.util.List;

/**
 * ADAPTER PATTERN - Adaptee
 *
 * Sistem nilai lama (legacy) yang tidak boleh diubah.
 * Hanya mengembalikan teks mentah dengan format "NIM;KODE_MK;ANGKA".
 */
public class SistemNilaiLama {

    private final List<String> data = List.of(
        "2201001;IF201;88",
        "2201001;IF202;74",
        "2201002;IF201;65",
        "2201002;IF202;91"
    );

    public String ambilDataMentah(String nim, String kodeMk) {
        for (String baris : data) {
            if (baris.startsWith(nim + ";" + kodeMk + ";")) {
                return baris;
            }
        }
        return null;
    }
}
