Program Jadwal Harian Java (Refactored)

          PENJELASAN
         TAUFIKURAHMAN

Program ini adalah aplikasi Jadwal Harian Sederhana berbasis Java Console.
Fungsinya untuk mencatat dan menampilkan aktivitas harian secara terstruktur.
Program ini telah direfaktoring agar lebih rapi, menggunakan OOP, interface, 
dan inheritance.
Program menampilkan jadwal kegiatan mulai dari pagi hingga malam dengan 
format waktu dan aktivitas. Jika belum ada kegiatan yang dicatat, program akan 
menampilkan pesan pemberitahuan.

Struktur Kode
1. sabtu (Class)

Sebagai superclass untuk menyimpan konstanta JADWAL_PROGRAM.

JADWAL_PROGRAM = "JADWAL HARI INI".

public class sabtu {
public static final String JADWAL_PROGRAM = "JADWAL HARI INI";
}

2. Minggu (Interface)

Sebagai marker interface.

Digunakan untuk menandai kelas AFTER sebagai implementasi interface ini.

public interface Minggu {
}

3. AFTER (Class)

Meng-extend class sabtu dan mengimplementasikan interface Minggu.

Menyimpan daftar aktivitas harian dalam bentuk ArrayList<String>.

Memiliki method:

tambahAktivitas(String waktu, String aktivitas) → menambahkan aktivitas baru.

cetak() → menampilkan seluruh aktivitas dengan header dan footer.

fortmatdata(String w, String a) → memformat data menjadi "waktu | aktivitas".

tampilkanHeader() → menampilkan judul program dan garis pembatas.

class AFTER extends sabtu implements Minggu {
private final List<String> daftarAktivitas;

    public AFTER() {
        this.daftarAktivitas = new ArrayList<>();
    }

    public void tambahAktivitas(String w, String a) {
        String entry = fortmatdata(w, a);
        daftarAktivitas.add(entry);
    }

    private static String fortmatdata(String w, String a) {
        return w + " | " + a;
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
        System.out.println("-------------------------------------");
    }

    private void tampilkanHeader() {
        System.out.println("-------------------------------------");
        System.out.println("== " + JADWAL_PROGRAM + " ==");
        System.out.println("-------------------------------------");
    }
}

4. JadwalHarian (Class)

Contoh versi refactoring tambahan yang memisahkan logika penjadwalan.

Menyimpan agenda dalam ArrayList.

Method:

add(String waktu, String aktivitas) → menambah aktivitas ke agenda.

cetak() → menampilkan seluruh agenda dengan header/footer.

batas() → menghasilkan garis pembatas ("-------------------------------------").

5. Main (Class)

Class ini menjalankan program.

Membuat instance AFTER, menambahkan beberapa kegiatan, lalu menampilkan jadwal.

public class Main {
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

Fitur Utama

Menambahkan aktivitas harian dengan waktu dan kegiatan.

Menampilkan seluruh kegiatan dengan format rapi.

Menggunakan konstanta, inheritance, dan interface untuk struktur OOP yang jelas.

Menghindari duplikasi kode dengan penggunaan metode fortmatdata dan tampilkanHeader.

Output
-------------------------------------
== JADWAL HARI INI ==
-------------------------------------
-> 07:00 | Sarapan
-> 08:00 | Mulai Kerja
-> 12:00 | Makan Siang
-> 17:00 | Olahraga Sore
-> 20:00 | Belajar Coding
-> 23:00 | Tidur
-------------------------------------