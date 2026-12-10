public class Pengunjungcafe17 {

    static void daftarPengunjung (String... namaPengunjung){
        System.out.println("Daftar Nama Pengunjung: ");
        for (String nama:namaPengunjung){
            System.out.println("- " + namaPengunjung);
        }
    }
    public static void main(String[] args) {
        String[] tamu = {"Ali", "Budi", "Citra"};
        daftarPengunjung(tamu);
    }
}