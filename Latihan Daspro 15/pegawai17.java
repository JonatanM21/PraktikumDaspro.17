import java.util.Scanner;

public class pegawai17 {
    public static void main(String[] args) {
        Scanner Jonatan = new Scanner(System.in);

        System.out.print("Jumlah pegawai: ");
        int n = Jonatan.nextInt();

        String[] nama = new String[n];
        int[][] jam = new int[n][5];

        Jonatan.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.print("Nama pegawai ke-" + (i + 1) + ": ");
            nama[i] = Jonatan.nextLine();

            for (int j = 0; j < 5; j++) {
                System.out.print("Jam kerja hari " + (j + 1) + ": ");
                jam[i][j] = Jonatan.nextInt();

                while (jam[i][j] < 0 || jam[i][j] > 12) {
                    System.out.println("Jam tidak valid");
                    System.out.print("Jam kerja hari " + (j + 1) + ": ");
                    jam[i][j] = Jonatan.nextInt();
                }
            }
            Jonatan.nextLine();
        }
        System.out.println("============================");
        for (int i = 0; i < n; i++) {
            int total = 0;
            for (int j = 0; j < 5; j++) {
                total += jam[i][j];
            }
            int terbanyak = cariJamTerbanyak(jam[i]);
            String status = tentukanStatusLembur(total);

            System.out.println("Nama            : " + nama[i]);
            System.out.println("Total jam       : " + total);
            System.out.println("Jam terbanyak   : " + terbanyak);
            System.out.println("Status          : " + status);
        }
        int hariTertinggi = 0;
        int totalTertinggi = -1;

        for (int j = 0; j < 5; j++) {
            int totalHari = 0;
            for (int i = 0; i < n; i++) {
                totalHari += jam[i][j];
            }
            System.out.println("Hari " + (j + 1) + " : " + totalHari);

            if (totalHari > totalTertinggi) {
                totalTertinggi = totalHari;
                hariTertinggi = j + 1;
            }
        }
        System.out.println("Hari dengan total tertinggi: hari " + hariTertinggi + " (" + totalTertinggi + " jam)");
    }

    public static int cariJamTerbanyak(int[] jamKerja) {
        int max = jamKerja[0];
        for (int i = 1; i < jamKerja.length; i++) {
            if (jamKerja[i] > max) {
                max = jamKerja[i];
            }
        }
        return max;
    }

    public static String tentukanStatusLembur(int totalJam) {
        if (totalJam > 40) {
            return "LEMBUR";
        } else {
        return "TIDAK LEMBUR";
        }
    }
}

//Jumlah pegawai: 2
//Nama pegawai ke-1: sari
//Jam kerja hari 1: 8
//Jam kerja hari 2: 9
//Jam kerja hari 3: 10
//Jam kerja hari 4: 8
//Jam kerja hari 5: 9
//Nama pegawai ke-2: joko
//Jam kerja hari 1: 7
//Jam kerja hari 2: 8
//Jam kerja hari 3: 8
//Jam kerja hari 4: 6
//Jam kerja hari 5: 8
//============================
//Nama            : sari
//Total jam       : 44
//Jam terbanyak   : 10
//Status          : LEMBUR
//Nama            : joko
//Total jam       : 37
//Jam terbanyak   : 8
//Status          : TIDAK LEMBUR
//Hari 1 : 15
//Hari 2 : 17
//Hari 3 : 18
//Hari 4 : 14
//Hari 5 : 17
//Hari dengan total tertinggi: hari 3 (18 jam)