import  java.util.Scanner;
public class HitungBalok17 {

    static int hitungLuas(int pjg, int lb){
        int Luas = pjg * lb;
        return  Luas;
    }

    static int hitungVolume(int tinggi, int a ,int b){
        int volume = hitungLuas(a, b)* tinggi;
        return volume;
    }
    public static void main(String[] args) {
        Scanner JONATAN = new Scanner(System.in);
        int p,l,t,L,vol;

        System.out.println("Masukkan Panjang");
        p = JONATAN.nextInt();

        System.out.println("Masukkan Lebar");
        l = JONATAN.nextInt();

        System.out.println("Masukkan tinggi");
        t = JONATAN.nextInt();

        L = hitungLuas(p,l);
        System.out.println("Luas Persegi Panjang Adalah" + L);
        vol = hitungVolume(p, l, t);
        System.out.println("Volume Balok adalah " + vol);

        JONATAN.close();
    }
}
