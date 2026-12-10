import java.util.Scanner;

public class Kafe17 {

    public static int hitungTotalHarga17(int pilihanMenu, int banyakItem) {
        int [] hargaItems = {15000, 20000 , 22000 , 12000 , 10000 , 18000};

        int hargaTotal = hargaItems[pilihanMenu -1 ] * banyakItem;
        return hargaTotal;
    }
    public static  void Menu(String namaPelanggan, boolean isMember) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda dalah member, dapat diskon 10% untuk setip pembelian! ");
        }
        while (true) {
            Scanner JONATAN = new Scanner(System.in);
            System.out.println("===== MENU RESTO KAFE =====");
            System.out.println("1. Kopi Hitam - rp 15.000");
            System.out.println("2. Cappuccino - rp 20.000");
            System.out.println("3.   Latte    - rp 22.000");
            System.out.println("4. Teh Tarik  - rp 12.000");
            System.out.println("5. Roti Bakar - rp 10.000");
            System.out.println("6. Mie Goreng - rp 18.000");
            System.out.println("=============================");
            System.out.println("Silahkan pilih menu yang anda inginkan.");
            
            int totalBayar=0;
            
            System.out.print("\nMasukkan nomor menu yang ingin adan pesan: ");
            int pilihanMenu = JONATAN.nextInt();
            
            if (pilihanMenu == 0) {
                break;
            }
            if (pilihanMenu < 1 || pilihanMenu > 6) {
                System.out.println("Menu tidak tersedia");
                continue;
            }
            System.out.print("Masukkan jumlah item yang ingin di pesan: ");
            int banyakItem = JONATAN.nextInt();
            
            totalBayar = hitungTotalHarga17(pilihanMenu, banyakItem);

        System.out.println("Total harga untuk pesanan Anda: Rp" + totalBayar);
    }
} public static void main(String[] args) {
        Scanner JONATAN = new Scanner(System.in);Menu("Andi",true);
    }
}