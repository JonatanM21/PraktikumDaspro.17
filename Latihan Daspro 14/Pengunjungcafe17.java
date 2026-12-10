public class Pengunjungcafe17 {

    static int hitungTotalBelanja(int... harga) {
        int total = 0;

        for (int nilai : harga) {
            total += nilai;
        }
        return total;
    }
    public static void main(String[] args) {
         System.out.println("1 argumen: " + hitungTotalBelanja(10000));
        System.out.println("3 argumen: " + hitungTotalBelanja(10000, 15000, 20000));
        System.out.println("5 argumen: " + hitungTotalBelanja(10000, 15000, 20000, 5000, 10000));
    }
}