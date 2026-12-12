import java.util.Scanner;

public class tabungKerucut17{

    static double luasLingkaran(double r) {
        return Math.PI * r * r;
    }

    static double volumeTabung(double r, double t) {
        return luasLingkaran(r) * t;
    }

    static double luasPermukaanTabung(double r, double t) {
        return 2 * luasLingkaran(r) + 2 * Math.PI * r * t;
    }

    static double volumeKerucut(double r, double t) {
        return volumeTabung(r, t) / 3;
    }

    public static void main(String[] args) {
        Scanner JONATAN = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("===================");
            System.out.println("1. Volume Tabung");
            System.out.println("2. Luas Permukaan Tabung");
            System.out.println("3. Volume Kerucut");
            System.out.print("Pilih menu: ");
            pilihan = JONATAN.nextInt();

            if (pilihan >= 1 && pilihan <= 3) {
                System.out.print("Masukkan jari-jari: ");
                double r = JONATAN.nextDouble();

                System.out.print("Masukkan tinggi: ");
                double t = JONATAN.nextDouble();

                if (r <= 0 || t <= 0) {
                    System.out.println("Jari-jari dan tinggi harus lebih dari 0");
                    continue;
                }

                switch (pilihan) {
                    case 1:
                        System.out.println("Volume Tabung: " + volumeTabung(r, t));
                        break;
                    case 2:
                        System.out.println("Luas Permukaan Tabung: " + luasPermukaanTabung(r, t));
                        break;
                    case 3:
                        System.out.println("Volume Kerucut: " + volumeKerucut(r, t));
                        break;
                }

            } else if (pilihan != 0) {
                System.out.println("Pilihan tidak tersedia!");
            }
        } while (pilihan != 0);
        
        JONATAN.close();
    }
}
