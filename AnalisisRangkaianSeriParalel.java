import java.util.Scanner;

public class AnalisisRangkaianSeriParalel {

    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        int pilihan;

        do {
            System.out.println("\n======================================");
            System.out.println("   ANALISIS RANGKAIAN SERI PARALEL");
            System.out.println("======================================");
            System.out.println("1. Analisis Rangkaian Seri");
            System.out.println("2. Analisis Rangkaian Paralel");
            System.out.println("3. Informasi Program");
            System.out.println("4. Keluar");
            System.out.println("======================================");

            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();

            switch (pilihan) {
                case 1:
                    rangkaianSeri();
                    break;

                case 2:
                    rangkaianParalel();
                    break;

                case 3:
                    informasi();
                    break;

                case 4:
                    System.out.println(
                        "Terima kasih telah menggunakan program."
                    );
                    break;

                default:
                    System.out.println("Pilihan tidak tersedia!");
            }

        } while (pilihan != 4);

        input.close();
    }

    // RANGKAIAN SERI
    static void rangkaianSeri() {

        System.out.println("\n===== RANGKAIAN SERI =====");

        System.out.print("Masukkan jumlah resistor: ");
        int jumlah = input.nextInt();

        if (jumlah < 1) {
            System.out.println("Jumlah resistor tidak valid!");
            return;
        }

        double totalR = 0;

        for (int i = 1; i <= jumlah; i++) {
            System.out.print("Resistor R" + i + " (Ohm): ");
            double r = input.nextDouble();

            if (r <= 0) {
                System.out.println("Nilai resistor harus positif!");
                return;
            }

            totalR += r;
        }

        System.out.print("Masukkan tegangan (Volt): ");
        double tegangan = input.nextDouble();

        if (tegangan <= 0) {
            System.out.println("Tegangan harus positif!");
            return;
        }

        double arus = tegangan / totalR;

        System.out.println("\n===== HASIL ANALISIS SERI =====");
        System.out.printf("Hambatan total : %.2f Ohm%n", totalR);
        System.out.printf("Tegangan       : %.2f Volt%n", tegangan);
        System.out.printf("Arus total     : %.4f Ampere%n", arus);

        System.out.println("Jenis rangkaian: Seri");
        System.out.println("Karakteristik  : Arus sama pada setiap resistor.");
    }

    // RANGKAIAN PARALEL
    static void rangkaianParalel() {

        System.out.println("\n===== RANGKAIAN PARALEL =====");

        System.out.print("Masukkan jumlah resistor: ");
        int jumlah = input.nextInt();

        if (jumlah < 1) {
            System.out.println("Jumlah resistor tidak valid!");
            return;
        }

        double jumlahKebalikan = 0;

        for (int i = 1; i <= jumlah; i++) {
            System.out.print("Resistor R" + i + " (Ohm): ");
            double r = input.nextDouble();

            if (r <= 0) {
                System.out.println("Nilai resistor harus positif!");
                return;
            }

            jumlahKebalikan += 1.0 / r;
        }

        System.out.print("Masukkan tegangan (Volt): ");
        double tegangan = input.nextDouble();

        if (tegangan <= 0) {
            System.out.println("Tegangan harus positif!");
            return;
        }

        double totalR = 1.0 / jumlahKebalikan;
        double arus = tegangan / totalR;

        System.out.println("\n===== HASIL ANALISIS PARALEL =====");
        System.out.printf("Hambatan total : %.2f Ohm%n", totalR);
        System.out.printf("Tegangan       : %.2f Volt%n", tegangan);
        System.out.printf("Arus total     : %.4f Ampere%n", arus);

        System.out.println("Jenis rangkaian: Paralel");
        System.out.println("Karakteristik  : Tegangan sama pada setiap cabang.");
    }

    // INFORMASI PROGRAM
    static void informasi() {

        System.out.println("\n===== INFORMASI PROGRAM =====");
        System.out.println("Nama Program : Analisis Rangkaian Seri Paralel");
        System.out.println("Bahasa       : Java");
        System.out.println("Materi       : Dasar Kelistrikan");
        System.out.println("Fungsi       : Menghitung hambatan dan arus listrik");
    }
}