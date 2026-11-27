import java.util.Scanner;

public class BioskopWithScanner17 {
    public static void main(String[] args) {
        Scanner Jonatan = new Scanner(System.in);

        int baris,kolom;
        String nama,pilihan;
        String[][] penonton = new String[4][2];
        
        while (true) {

            System.out.print("Masukkan nama: ");
            nama = Jonatan.nextLine();
            System.out.print("Masukkan Baris: ");
            baris = Jonatan.nextInt();
            System.out.print("Masukkan Kolom: ");
            kolom = Jonatan.nextInt();
            Jonatan.nextLine();

            penonton[baris - 1][kolom -1] = nama;

            System.out.print("Input Penonton Lainnya?(y/n)");
            pilihan = Jonatan.nextLine();

            if (pilihan.equalsIgnoreCase("n")) {
                break;
            }
            
        }
    }
}
