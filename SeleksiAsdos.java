import java.util.Scanner;

public class SeleksiAsdos {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Program Sistem Seleksi Asisten Dosen ===");
        System.out.println("Silakan masukkan nilai akhir (0-100) untuk mata kuliah berikut:");

        System.out.print("1. Struktur Data: ");
        double nilaiSD = input.nextDouble();

        System.out.print("2. Pemrograman Berorientasi Objek: ");
        double nilaiPBO = input.nextDouble();

        System.out.print("3. Basis Data: ");
        double nilaiBD = input.nextDouble();

        System.out.print("4. Algoritma dan Pemrograman: ");
        double nilaiAlpro = input.nextDouble();

        System.out.print("5. Rekayasa Perangkat Lunak: ");
        double nilaiRPL = input.nextDouble();

        double rataRata100 = (nilaiSD + nilaiPBO + nilaiBD + nilaiAlpro + nilaiRPL) / 5.0;
        double rataRata4_0 = (rataRata100 / 100.0) * 4.0;

        String predikat = "";
        if (rataRata4_0 >= 3.75) {
            predikat = "A (Sangat Baik)";
        } else if (rataRata4_0 >= 3.50) { 
            predikat = "AB (Baik Sekali)";
        } else if (rataRata4_0 >= 3.00) { 
            predikat = "B (Baik)";
        } else if (rataRata4_0 >= 2.50) { 
            predikat = "BC (Cukup)";
        } else { 
            predikat = "C (Kurang)";
        }

        System.out.println("\n--- Hasil Penilaian Akademik ---");
        System.out.printf("Rata-rata Nilai (skala 4.0): %.2f\n", rataRata4_0);
        System.out.println("Predikat Prestasi: " + predikat);

        if (predikat.equals("A (Sangat Baik)") || predikat.equals("AB (Baik Sekali)")) {
            System.out.println("Selamat! Anda memenuhi syarat predikat untuk melanjutkan proses seleksi.");

            System.out.println("\n--- Daftar Mata Kuliah Yang Dapat Diajukan Untuk Posisi Asisten Dosen ---");
            System.out.println("1. Struktur Data");
            System.out.println("2. Pemrograman Berorientasi Objek");
            System.out.println("3. Basis Data");
            System.out.println("4. Algoritma dan Pemrograman");
            System.out.println("5. Rekayasa Perangkat Lunak");
            System.out.print("Silakan pilih mata kuliah yang Anda ajukan (1-5): ");
            int pilihan = input.nextInt();

            double nilaiPilihan = 0;
            String namaMK = "";

            switch (pilihan) {
                case 1:
                    nilaiPilihan = nilaiSD;
                    namaMK = "Struktur Data";
                    break;
                case 2:
                    nilaiPilihan = nilaiPBO;
                    namaMK = "Pemrograman Berorientasi Objek";
                    break;
                case 3:
                    nilaiPilihan = nilaiBD;
                    namaMK = "Basis Data";
                    break;
                case 4:
                    nilaiPilihan = nilaiAlpro;
                    namaMK = "Algoritma dan Pemrograman";
                    break;
                case 5:
                    nilaiPilihan = nilaiRPL;
                    namaMK = "Rekayasa Perangkat Lunak";
                    break;
                default:
                    System.out.println("Pilihan tidak valid. Program dihentikan.");
                    input.close();
                    return; // Keluar dari program jika pilihan salah

                    System.out.println("\n--- Hasil Seleksi Mata Kuliah ---");
            System.out.println("Mata Kuliah Pilihan: " + namaMK);
            System.out.println("Nilai Anda: " + nilaiPilihan);

            if (nilaiPilihan >= 75) {
                System.out.println("SELAMAT! Anda dinyatakan eligible untuk menjadi Asisten Dosen " + namaMK + ".");
            } else {
                System.out.println("Maaf, nilai Anda belum memenuhi syarat minimal (>= 75) untuk mata kuliah ini.");
            }

        } else {
            System.out.println("Maaf, Anda belum memenuhi syarat predikat untuk mendaftar sebagai Asisten Dosen.");
            System.out.println("Program berakhir.");
        }
        input.close();
    }
}
