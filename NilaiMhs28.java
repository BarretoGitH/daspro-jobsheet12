import java.util.Scanner;

public class NilaiMhs28 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int jmlMhs = 0, jmlLulus = 0, jmlTidakLulus = 0;
        String tambahMhs;
        do {

            System.out.print("Masukkan nama mhs:");
            String namaMhs = sc.nextLine();

            System.out.print("Masukkan nilai kuis:");
            double nilaiKuis;
            do {
                nilaiKuis = sc.nextDouble();
                if (nilaiKuis < 0 || nilaiKuis > 100) {
                    System.out.println("nilai tidak valid silahkan ulangi");

                }
            } while (nilaiKuis < 0 || nilaiKuis > 100);

            System.out.print("Nilai UTS:");
            double nilaiUTS;
            do {
                nilaiUTS = sc.nextDouble();
                if (nilaiUTS < 0 || nilaiUTS > 100) {
                    System.out.println("nilai tidak valid silahkan ulangi");

                }
            } while (nilaiUTS < 0 || nilaiUTS > 100);

            System.out.print("Nilai UAS:");
            double nilaiUAS;
            do {
                nilaiUAS = sc.nextDouble();
                if (nilaiUAS < 0 || nilaiUAS > 100) {
                    System.out.println("nilai tidak valid silahkan ulangi");

                }
            } while (nilaiUAS < 0 || nilaiUAS > 100);

            System.out.println("Masukkan 5 nilai tugas: ");
            double nilaiTugas[] = new double[5];

            double totalTugas = 0;
            for (int i = 0; i < nilaiTugas.length; i++) {
                do {
                    System.out.print("Nilai tugas ke-" + (i + 1) + " (0-100):");
                    nilaiTugas[i] = sc.nextDouble();
                    if (nilaiTugas[i] < 0 || nilaiTugas[i] > 100) {
                        System.out.println("Nilai tidak valid silahkan ulangi");
                    }

                } while (nilaiTugas[i] < 0 || nilaiTugas[i] > 100);
                totalTugas += nilaiTugas[i];
            }

            double rataRataTugas = totalTugas / nilaiTugas.length;

            double NA = hitungNilaiAkhir(nilaiKuis, nilaiUTS, nilaiUAS, rataRataTugas);
            String status = tentukanStatus(NA);

            System.out.println("Nilai akhir " + namaMhs + " :" + NA + " Status: " + status);

            sc.nextLine();
            System.out.print("Tambah Mahasiswa (y/t)?: ");
            tambahMhs = sc.nextLine();

            jmlMhs++;
            if (status.equals("LULUS")) {
                jmlLulus++;
            } else {
                jmlTidakLulus++;
            }

        } while (tambahMhs.equalsIgnoreCase("y"));

        System.out.println("Total Mahasiswa " + jmlMhs);
        System.out.println("Jumlah Mhs Lulus: " + jmlLulus);
        System.out.println("Jumlah Mhs Tidak Lulus: " + jmlTidakLulus);

        sc.close();

    }

    static double hitungNilaiAkhir(double nilaiKuis, double nilaiUts, double nilaiUAS, double rataRata) {
        double nilaiAkhir = (0.35 * nilaiKuis) + (0.15 * nilaiUts) + (0.30 * nilaiUAS) + (0.20 * rataRata);
        return nilaiAkhir;
    }

    static String tentukanStatus(double nilaiAkhir) {
        if (nilaiAkhir > 50) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }

    }
}