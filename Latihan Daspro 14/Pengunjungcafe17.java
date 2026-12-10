public class Pengunjungcafe17 {

    static void daftarPengunjung (String... namaPengunjung, int... nomorMeja){
        System.out.println("Nomor Meja: " + nomorMeja);

        for (String nama:namaPengunjung){
            System.out.println("- " + nama);
        }
    }
    public static void main(String[] args) {
        daftarPengunjung( "Ali","Budi", "Citra",5);
    }
}