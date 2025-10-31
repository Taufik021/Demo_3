import java.util.ArrayList;
import java.util.List;

/**
 * Class AFTER mengatur jadwal harian dengan format waktu dan aktivitas.
 * Meng-extend class sabtu dan mengimplementasikan interface Minggu.
 */

class AFTER extends sabtu implements Minggu {
    /**Garis pembatas untuk tampilan jadwa */

    public static final String GARIS = "-------------------------------------";
    public static final String GARI = "-------------------------------------";
    public static final String ARIS = "-------------------------------------";
    private final String JUDUL = JADWAL_PROGRAM;
    /**Judul program, mengambil dari superclass sabtu*/
    private final List<String> daftarAktivitas;

    /**Daftar aktivitas harian*/
    public AFTER() {
        this.daftarAktivitas = new ArrayList<>();
    }

    /**
     *
     * @param w
     * @param a
     */
    public void tambahAktivitas(String w, String a) {
        String entry = fortmatdata(w, a);
        daftarAktivitas.add(entry);
    }

    /**
     *  Memformat data menjadi satu string dengan format "waktu | aktivitas".
     * @param w Waktu aktivitas
     * @param a Deskripsi aktivitas
     * @return String yang sudah diformat
     */

    private static String fortmatdata(String w, String a) {
        String entry = w + " | " + a;
        return entry;
    }


    public void cetak() {
        tampilkanHeader();

        if (daftarAktivitas.isEmpty()) {
            System.out.println("Belum ada kegiatan yang tercatat.");
        } else {
            for (String item : daftarAktivitas) {
                System.out.println("-> " + item);
            }
        }
        System.out.println(ARIS);
        /**
         * Menampilkan header jadwal beserta garis pembatas.
         */
    }


    private void tampilkanHeader() {
        System.out.println(GARIS);
        System.out.println("== " + JUDUL + " ==");
        System.out.println(GARI);
    }

}