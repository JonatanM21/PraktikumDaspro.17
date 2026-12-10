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
        
        }public static int hitungDiskon(int total, String kodePromo, boolean isMember) {
            int persenDiskon = 0;
            if (kodePromo.equalsIgnoreCase("DISKON50")) {
                persenDiskon = 50;
            } else if (kodePromo.equalsIgnoreCase("DISKON30")) {
                persenDiskon = 30;
            } else {
                System.out.println("Kode promo invalid");
            }
            
            if (isMember) {
                persenDiskon += 10;
            }
            return total * persenDiskon / 100;
        
        } public static void main(String[] args) {
        Scanner JONATAN = new Scanner(System.in);

        System.out.print("Masukkan nama pelanggan: ");
        String nama = JONATAN.nextLine();
        System.out.print("Member? (y/n): ");
        char pilihanMember =JONATAN.next().charAt(0);

        boolean member = pilihanMember == 'y'|| pilihanMember == 'Y';
        
        Menu(nama, member);

        System.out.print("\nPilih nomor menu: ");
        int pilihanMenu = JONATAN.nextInt();

        if (pilihanMenu < 1 || pilihanMenu > 6) {
            System.out.println("Menu tidak tersedia!");
            return;
        }
         System.out.print("Masukkan jumlah pesanan: ");
         int banyakItem = JONATAN.nextInt();
         
         if (banyakItem <= 0) {
            System.out.println("Jumlah pesanan tidak valid!");
            return;
        }
        int total = hitungTotalHarga17(pilihanMenu, banyakItem);
        JONATAN.nextLine();

        System.out.print("Masukkan kode promo: ");
        String kodePromo =JONATAN.nextLine(); 

        int diskon = hitungDiskon(total, kodePromo, member);
        int totalBayar = total - diskon;

        System.out.println("\n============================");
        System.out.println("Total harga    : Rp" + total);
        System.out.println("Besar diskon   : Rp" + diskon);
        System.out.println("Total bayar    : Rp" + totalBayar);
    
    }
}