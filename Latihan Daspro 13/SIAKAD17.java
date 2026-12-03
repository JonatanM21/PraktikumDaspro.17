import java.util.Scanner;

public class SIAKAD17 {
    public static void main(String[] args) {
        Scanner JONATAN = new Scanner(System.in);

        System.out.print("Masukkan jumlah mahasiswa: ");
        int jumlahMahasiswa = JONATAN.nextInt();

        System.out.print("Masukkan jumlah mata kuliah: ");
        int jumlahMatkul = JONATAN.nextInt();

        int [][] nilai = new int [jumlahMahasiswa][jumlahMatkul];

        for (int i = 0; i < nilai.length; i++) {
            System.out.println("Input nilai mahasisa ke -" + (i + 1));
            double totalPerSiswa =0;

            for (int j = 0; j < nilai[i].length; j++) {
                System.out.println("Nilai mata kuliah" +(j + 1) + ": ");
                nilai[i][j]= JONATAN.nextInt();
                totalPerSiswa += nilai[i][j]; 
            }
             System.out.println("Nilai rata-rata: " + totalPerSiswa / nilai[i].length);
        }
        System.out.println("\n========================================");
        System.out.println("Rata-rata nilai setiap mata kuliah:"); 

        for (int j = 0; j < nilai.length; j++) {
             double totalPerMatkul = 0;

             for (int i = 0; i < nilai.length; i++) {
                totalPerMatkul += nilai[i][j];
             }
              System.out.println("Mata kuliah " + (j + 1) + ": " + totalPerMatkul / nilai.length);
        }
    }
    
}
