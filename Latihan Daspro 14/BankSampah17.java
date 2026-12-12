import java.util.Scanner;

public class BankSampah17{
    static Scanner JONATAN = new Scanner(System.in);

    static double[] inputSetoran(int n) {
        double[] setoran = new double[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Berat setoran nasabah " + (i + 1) + " (kg): ");
            setoran[i] = JONATAN.nextDouble();
        }
        return setoran;
    }

    static void tampilSetoran(double[] setoran) {
        System.out.println("=== DATA SETORAN ===");

        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah " + (i + 1) + ": " + setoran[i] + " kg");
        }
    }

    static double totalSetoran(double[] setoran) {
        double total = 0;

        for (double berat : setoran) {
            total += berat;
        }
        return total;
    }

    static double hitungSaldo(double berat, double harga) {
        return berat * harga;
    }

    static int nasabahTerbanyak(double[] setoran) {
        int indeks = 0;

        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[indeks]) { indeks = i;
            }
        }
        return indeks;
    }
    public static void main(String[] args) {

        System.out.print("Masukkan jumlah nasabah: ");
        int n = JONATAN.nextInt();

        if (n <= 0) {
            System.out.println("Jumlah nasabah tidak valid.");
            JONATAN.close();
            return;
        }
        double[] dataSetoran = inputSetoran(n);

        tampilSetoran(dataSetoran);
        double total = totalSetoran(dataSetoran);

        System.out.println("=== SALDO NASABAH ===");

        for (int i = 0; i < dataSetoran.length; i++) {
            double saldo = hitungSaldo(dataSetoran[i], 3000);

            System.out.println("Nasabah " + (i + 1) + ": Rp" + saldo);
        }

        int terbesar = nasabahTerbanyak(dataSetoran);

        System.out.println("Total seluruh setoran: " + total + " kg");
        System.out.println("Nasabah dengan setoran terbesar: " + (terbesar + 1));
        System.out.println("Berat setoran terbesar: " + dataSetoran[terbesar] + " kg");

        JONATAN.close();
    }
}
