import java.util.Scanner;

public class NilaiMhs17 {
    public static void main(String[] args) {
        Scanner Jonatan = new Scanner(System.in);

        int jumlahMhs = 0,jumlahLulus = 0,jumlahTidakLulus = 0;
        String lagi;

        do {
            System.out.print("Nama mahasiswa: ");
            String nama = Jonatan.nextLine();

            double kuis = inputNilai(Jonatan, "Nilai Kuis");
            double uts = inputNilai(Jonatan, "Nilai UTS");
            double uas = inputNilai(Jonatan, "Nilai UAS");
            double totalTugas = 0;

            for (int i = 1; i <= 5; i++) {
                totalTugas += inputNilai(Jonatan, "Nilai Tugas " + i);
            }

            double rataTugas = totalTugas / 5;
            double na = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            String status = tentukanStatus(na);

            System.out.println("Nama        : " + nama);
            System.out.println("Nilai Akhir : " + na);
            System.out.println("Status      : " + status);

            jumlahMhs++;
            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }

            Jonatan.nextLine();
            System.out.print("Tambah mahasiswa? (y/t): ");
            lagi = Jonatan.nextLine();
        } while (lagi.equalsIgnoreCase("y"));

        System.out.println("====================================");
        System.out.println("Jumlah mahasiswa : " + jumlahMhs);
        System.out.println("Jumlah lulus     : " + jumlahLulus);
        System.out.println("Jumlah tidak lulus: " + jumlahTidakLulus);
    }

    public static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
        return 0.35 * kuis + 0.15 * uts + 0.30 * uas + 0.20 * rataTugas;
    }

    public static String tentukanStatus(double na) {
        if (na > 50) {
            return "LULUS";
        } else {
        return "TIDAK LULUS";
        }
    }

    public static double inputNilai(Scanner Jonatan, String label) {
        double nilai;
        do {
            System.out.print(label + " (0-100): ");
            nilai = Jonatan.nextDouble();
            if (nilai < 0 || nilai > 100) {
                System.out.println("Nilai tidak valid");
            }
        } while (nilai < 0 || nilai > 100);
        return nilai;
    }
}
//Nama mahasiswa: Jonatan
//Nilai Kuis (0-100): 66
//Nilai UTS (0-100): 40
//Nilai UAS (0-100): 80
//Nilai Tugas 1 (0-100): 78
//Nilai Tugas 2 (0-100): 78
//Nilai Tugas 3 (0-100): 78
//Nilai Tugas 4 (0-100): 78
//Nilai Tugas 5 (0-100): 7
//Nama        : Jonatan
//Nilai Akhir : 65.86
//Status      : LULUS
//Tambah mahasiswa? (y/t): t
//====================================
//Jumlah mahasiswa : 1
//Jumlah lulus     : 1
//Jumlah tidak lulus: 0