/**
 * Class Main sebagai entry point program untuk menjalankan contoh jadwal harian.
 */
public class Main {
    /**
     * Method main, membuat instance AFTER, menambahkan beberapa aktivitas,
     * lalu mencetak jadwal harian.
     *
     * @param args Argumen baris perintah (tidak digunakan)
     */
    public static void main(String[] args) {
        AFTER jadwal = new AFTER();

        jadwal.tambahAktivitas("07:00", "Sarapan");
        jadwal.tambahAktivitas("08:00", "Mulai Kerja");
        jadwal.tambahAktivitas("12:00", "Makan Siang");
        jadwal.tambahAktivitas("17:00", "Olahraga Sore");
        jadwal.tambahAktivitas("20:00", "Ngerjain Tugas");
        jadwal.tambahAktivitas("23:00", "Tidur");

        jadwal.cetak();
    }
}
