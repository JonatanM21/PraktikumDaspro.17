public class RekapLaundry17 {

    static String[] layanan = {"Cuci Kering","Cuci Setrika","Setrika Saja","Express"
    };

    static int[] harga = { 6000, 8000, 5000, 12000
    };

    static String[] hari = { "Senin", "Selasa", "Rabu","Kamis", "Jumat", "Sabtu"
    };

    static int[][] inputData() {
        int[][] data = {
            {12, 15, 10, 18, 20, 25},
            {20, 18, 22, 15, 30, 35},
            {8, 5, 10, 7, 6, 12},
            {3, 6, 2, 5, 8, 10}
        };
        return data;
    }

    static void tampilData(int[][] data) {
        System.out.println("=== REKAP DATA LAUNDRY ===");
        System.out.printf("%-18s", "Layanan");

        for (String h : hari) {
            System.out.printf("%8s", h);
        }

        System.out.println();

        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-18s", layanan[i]);

            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%8d", data[i][j]);
            }
            System.out.println();
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;

        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    static void layananTertinggi(int[][] data) {
        int indeks = 0;

        for (int i = 1; i < data.length; i++) {

            if (totalPerLayanan(data, i)
                    > totalPerLayanan(data, indeks)) {
                indeks = i;
            }
        }

        System.out.println("Layanan paling banyak: " + layanan[indeks]);
        System.out.println("Total berat: " + totalPerLayanan(data, indeks) + " kg");
    }

    static int hariTersibuk(int[][] data) {
        int indeks = 0;

        for (int j = 0; j < data[0].length; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }

            int totalTerbesar = 0;

            for (int i = 0; i < data.length; i++) {
                totalTerbesar += data[i][indeks];
            }

            if (totalHari > totalTerbesar) {
                indeks = j;
            }
        }
        return indeks;
    }

    static void hitungPendapatan(int[][] data) {

        int totalPendapatan = 0;
        System.out.println("=== PENDAPATAN LAUNDRY ===");

        for (int i = 0; i < data.length; i++) {
            int berat = totalPerLayanan(data, i);
            int pendapatan = berat * harga[i];

            totalPendapatan += pendapatan;

            System.out.println(layanan[i] + ": Rp" + pendapatan);
        }
        System.out.println("Total pendapatan: Rp" + totalPendapatan);
    }
    public static void main(String[] args) {

        int[][] data = inputData();

        tampilData(data);

        System.out.println("=== TOTAL BERAT PER LAYANAN ===");

        for (int i = 0; i < layanan.length; i++) {
            System.out.println(layanan[i] + ": " + totalPerLayanan(data, i) + " kg");
        }

        layananTertinggi(data);
        int sibuk = hariTersibuk(data);

        System.out.println("Hari tersibuk: "+ hari[sibuk]);
        hitungPendapatan(data);
    }
}
