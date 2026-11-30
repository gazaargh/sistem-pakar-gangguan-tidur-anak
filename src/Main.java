import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Registrasi dan Login
        User user = new User(1, "Syabrina Nurhalizah", "syabrina_nurhalizah", "12345", "orang_tua", "2026-10-14");
        user.simpanUser(user);
        System.out.println("Registrasi berhasil");

        Scanner input = new Scanner(System.in);
        System.out.println("=== Login Orang Tua ===");
        System.out.print("Username: ");
        String username = input.nextLine();
        System.out.print("Password: ");
        String password = input.nextLine();

        User akun = user.getUser(username);
        if (akun == null || !akun.cekPassword(password)) {
            System.out.println("Username atau password salah");
            return;
        }
        System.out.println("Login berhasil");

        // Kelola data oleh Admin/Pakar
        Gejala g01 = new Gejala(1, "G01", "Sulit memulai tidur");
        g01.create(g01);
        Gejala g02 = new Gejala(2, "G02", "Sering terbangun tengah malam");
        g02.create(g02);

        Gangguan gt01 = new Gangguan(1, "GT01", "Insomnia Anak",
                "Kesulitan memulai jam tidur yang teratur", "Terapkan jadwal tidur teratur");
        gt01.create(gt01);

        Gejala g03 = new Gejala(3, "G03", "Mendengkur keras saat tidur");
        g03.create(g03);
        Gejala g04 = new Gejala(4, "G04", "Mengompol saat tidur");
        g04.create(g04);

        Gangguan gt02 = new Gangguan(2, "GT02", "Sleep Apnea Obstruktif",
                "Napas terganggu saat tidur", "Segera konsultasikan pada dokter");
        gt02.create(gt02);

        Aturan r01 = new Aturan(1, "R01", 1);
        r01.tambahGejala(g01);
        r01.tambahGejala(g02);
        r01.create(r01);

        Aturan r02 = new Aturan(2, "R02", 2);
        r02.tambahGejala(g03);
        r02.tambahGejala(g04);
        r02.create(r02);

        System.out.println("Jumlah gejala: " + g01.getAll().size());
        System.out.println("Jumlah gangguan: " + gt01.getAll().size());
        System.out.println("Jumlah aturan: " + r01.getAll().size());

        // Input data anak
        System.out.print("Nama anak: ");
        String nama = input.nextLine();
        System.out.print("Usia anak: ");
        int usia = Integer.parseInt(input.nextLine());
        System.out.print("Jenis kelamin: ");
        String jenisKelamin = input.nextLine();

        Anak anak = new Anak(1, 1, nama, usia, jenisKelamin, "2026-10-14");
        anak.createAnak(anak);
        System.out.println("Data anak berhasil disimpan");

        // Pilih gejala
        Gejala[] gejala = {g01, g02, g03, g04};
        String[] pertanyaan = {
            "Sulit memulai tidur",
            "Sering terbangun tengah malam",
            "Mendengkur keras saat tidur",
            "Mengompol saat tidur"
        };
        List<Gejala> dipilih = new ArrayList<>();
        for (int i = 0; i < gejala.length; i++) {
            System.out.print(pertanyaan[i] + "? (y/t): ");
            if (input.nextLine().equalsIgnoreCase("y")) dipilih.add(gejala[i]);
        }

        // Proses forward chaining
        int gangguanId = r01.prosesDiagnosis(dipilih);
        if (gangguanId == 0) {
            System.out.println("Gangguan belum ditemukan");
        } else {
            Gangguan hasil = gt01.getById(gangguanId);
            System.out.println("Hasil diagnosis: " + hasil.getNama());
            System.out.println("Saran: " + hasil.getSaranPenanganan());

            Diagnosis diagnosis = new Diagnosis(1, 1, 1, gangguanId, "2026-10-14");
            diagnosis.simpanHasil(diagnosis);
            System.out.println("Jumlah riwayat diagnosis: " + diagnosis.getByUser(1).size());
        }
    }
}
