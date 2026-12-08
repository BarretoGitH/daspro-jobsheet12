import java.util.Scanner;

public class Pegawai_28 {

    static int cariJamTerbanyak(int jamPegawai[]) {
        int terbanyak = jamPegawai[0];
        for (int j = 1; j < jamPegawai.length; j++)
            if (jamPegawai[j] > terbanyak) {
                terbanyak = jamPegawai[j];
            }
        return terbanyak;

    }

    static String tentukanStatusLembur(int totalJam) {
        if (totalJam > 40) {
            return "LEMBUR";
        } else {
            return "TIDAK LEMBUR";
        }

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah pegawai:");
        int jumlahPegawai = sc.nextInt();
        sc.nextLine();

        do {
            System.out.print("Masukkan jumlah Pegawai (min 1): ");
            jumlahPegawai = sc.nextInt();
            if (jumlahPegawai <= 0) {
                System.out.println("Jumlah pegawai minimal 1, ulangi");
            }
        } while (jumlahPegawai <= 0);
        sc.nextLine();

        String nama[] = new String[jumlahPegawai];
        int jamKerja[][] = new int[jumlahPegawai][5];

        for (int i = 0; i < jumlahPegawai; i++) {
            System.out.print("Masukkan nama pegawai ke-" + (i + 1) + ":");
            nama[i] = sc.nextLine();

            for (int j = 0; j < 5; j++) {
                do {
                    System.out.print("Jam kerja " + nama[i] + " hari ke " + (j + 1) + "(0-12):");
                    jamKerja[i][j] = sc.nextInt();

                    if (jamKerja[i][j] < 0 || jamKerja[i][j] > 12) {
                        System.out.println("Jam tidak valid, ulangi!");
                    }
                } while (jamKerja[i][j] < 0 || jamKerja[i][j] > 12);
            }
            sc.nextLine();
        }

        System.out.println("Total Seluruh Pegawai");
        int totalPerHari[] = new int[5];
        for (int i = 0; i < jumlahPegawai; i++) {
            int totalJam = 0;
            for (int j = 0; j < 5; j++) {
                totalJam += jamKerja[i][j];
                totalPerHari[j] += jamKerja[i][j];
            }

            int terbanyak = cariJamTerbanyak(jamKerja[i]);
            String statusLembur = tentukanStatusLembur(totalJam);

            System.out.println(nama[i] + " Total " + totalJam + " terbanyak " + terbanyak + " Status " + statusLembur);

        }
        int idxHariTertinggi = 0;
        System.out.println("Total jam kerja per hari");
        for (int j = 0; j < 5; j++) {
            System.out.println("Hari ke-" + (j + 1) + ":" + totalPerHari[j]);
            if (totalPerHari[j] > totalPerHari[idxHariTertinggi]) {
                idxHariTertinggi = j;
            }
        }
        System.out.println("Hari dengan total jam kerja tertinggi " + (idxHariTertinggi + 1));

        sc.close();
    }

}