import java.util.Scanner;
 
public class Internet17 {
    public static void main(String[] args) {
        Scanner Jonatan = new Scanner(System.in);
        double[] hasilUji = new double[5];
        int jumlahGagal = 0;
 
        for (int i = 0; i < 5; i++) {
            System.out.print("Uji ke-" + (i + 1) + " (Mbps): ");
            hasilUji[i] = Jonatan.nextDouble();
            if (hasilUji[i] == 0) {
                jumlahGagal++;
            }
        }
        double rataRata = hitungRataRata(hasilUji, jumlahGagal);
        String status = tentukanStatus(rataRata);
 
        System.out.println("===================================");
        System.out.println("Jumlah uji gagal : " + jumlahGagal);
        System.out.println("Rata-rata        : " + rataRata + " Mbps");
        System.out.println("Status           : " + status);
    }

    public static double hitungRataRata(double[] hasilUji, int jumlahGagal) {
        double total = 0;
        int jumlahBerhasil = hasilUji.length - jumlahGagal;
 
        for (double nilai : hasilUji) {
            total += nilai;
        }
        if (jumlahBerhasil == 0) {
            return 0;
        }
        return total / jumlahBerhasil;
    }
 
    public static String tentukanStatus(double rataRata) {
        if (rataRata >= 20) {
            return "LAYAK";
        }else {
            return "TIDAK LAYAK";
        }
    }
}
//Uji ke-1 (Mbps): 25
//Uji ke-2 (Mbps): 0 
//Uji ke-3 (Mbps): 30
//Uji ke-4 (Mbps): 20
//Uji ke-5 (Mbps): 0
//===================================
//Jumlah uji gagal : 2
//Rata-rata        : 25.0 Mbps
//Status           : LAYAK

