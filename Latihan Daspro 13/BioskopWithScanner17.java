import java.util.Scanner;

public class BioskopWithScanner17 {
    public static void main(String[] args) {
        Scanner Jonatan = new Scanner(System.in);

        int baris,kolom,pilihan;
        String nama;
        String[][] penonton = new String[4][2];
        
        do {
            System.out.println("Pilih menu: ");
            System.out.println("1. Input data penonton");
            System.out.println("2. Tampilkan daftar penonton");
            System.out.println("3. Exit");
            pilihan= Jonatan.nextInt();
            Jonatan.nextLine();

            switch (pilihan) {
                case 1:
                     System.out.print("Masukkan nama: ");
                     nama = Jonatan.nextLine();
                     System.out.print("Masukkan Baris: ");
                     baris = Jonatan.nextInt();
                     System.out.print("Masukkan Kolom: ");
                     kolom = Jonatan.nextInt();
                    Jonatan.nextLine();

                    if (baris < 1 || baris > 4 ||kolom < 1 || kolom > 2) {
                        System.out.println("Baris atau kolom tidak tersedia");
                    }else if (penonton[baris - 1][kolom - 1] != null) {
                            System.out.println("kursi sudah terisi");
                        } else {
                            penonton[baris - 1][kolom -1] = nama;
                        }

                    break;

                 case 2:
                    System.out.println("\n=== DAFTAR PENONTON ===");

                    for (int i = 0; i < penonton.length; i++) {
                        for (int j = 0; j < penonton[i].length; j++) {
                            System.out.print(penonton[i][j] + "\t");
                        }
                        System.out.println();
                    }
                    break;

                case 3:
                    System.out.println("Program selesai.");
                    break;

                default:
                    System.out.println("Pilihan tidak tersedia.");
            }

        } while (pilihan != 3);

        Jonatan.close();
    }
}
 