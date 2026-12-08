import java.util.Scanner;

public class Kafe17 {
    public static  void Menu(String namaPelanggan,boolean isMember,int Jam) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda Adalah member, dapat diskon 10% untuk setip pembelian! ");
        }
        if (Jam >= 14 && Jam <= 16) {
            System.out.println("Happy Hour! Diskon 20% untuk semua minuman");
        }
        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - rp 15.000");
        System.out.println("2. Cappuccino - rp 20.000");
        System.out.println("3.   Latte    - rp 22.000");
        System.out.println("4. Teh Tarik  - rp 12.000");
        System.out.println("5. Roti Bakar - rp 10.000");
        System.out.println("6. Mie Goreng - rp 18.000");
        System.out.println("=============================");
        System.out.println("Silahkan pilih menu yang anda inginkan.");
    }
    public static void main(String[] args) {
        Scanner JONATAN = new Scanner(System.in);

        System.out.print("Input Nama Pelanggan :");
        String nama = JONATAN.nextLine();
        System.out.print("Status member (y/n) :");
        char pilihan = JONATAN.next().charAt(0);
        System.out.print("Input Jam Kunjung :");
        int Jam = JONATAN.nextInt();

        boolean member = pilihan == 'y' || pilihan =='Y';

        Menu(nama , member , Jam);
    }
}

