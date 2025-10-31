import java.util.ArrayList;
import java.util.List;

class JadwalHarian {

    private final String JUDUL = "JADWAL HARI INI";
    private final List<String> agenda;

    public JadwalHarian() {
        this.agenda = new ArrayList<>();
    }

    public void add(String w, String a) {
        String entry = w + " | " + a;
        agenda.add(entry);
    }

    public void cetak() {
        System.out.println(batas());
        System.out.println("== " + JUDUL + " ==");
        System.out.println(batas());

        if (agenda.isEmpty()) {
            System.out.println("Belum ada kegiatan yang tercatat.");
        } else {
            for (String item : agenda) {
                System.out.println("-> " + item);
            }
        }
        System.out.println(batas());

    }

    private static String batas() {
        return "-------------------------------------";
    }

    public static void main(String[] args) {
        AFTER jadwal = new AFTER();

        jadwal.tambahAktivitas("07:00", "Sarapan");
        jadwal.tambahAktivitas("08:00", "Mulai Kerja");
        jadwal.tambahAktivitas("12:00", "Makan Siang");
        jadwal.tambahAktivitas("17:00", "Olahraga Sore");
        jadwal.tambahAktivitas("20:00", "Belajar Coding");
        jadwal.tambahAktivitas("23:00", "Tidur");

        jadwal.cetak();
    }
}