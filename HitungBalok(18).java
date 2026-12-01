import java.util.Scanner;
class HitungBalok {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int p, l, t, L, vol;
        System.out.print("Masukkan Panjang Balok : ");
        p = input.nextInt();
        System.out.print("Masukkan Lebar Balok : ");
        l = input.nextInt();
        System.out.print("Masukkan Tinggi Balok : ");
        t = input.nextInt();
        L = hitungLuas(p, l);
        vol = hitungVolume(t, p, l);
        System.out.println("Luas persegi panjang adalah " + L);
        System.out.println("Volume balok adalah " + vol);
        }
    static int hitungLuas (int panjang, int lebar) {
        int Luas = panjang*lebar;
        return Luas;
    }
    static int hitungVolume (int tinggi, int a, int b) {
        int volume = a * b * tinggi;
        return volume;
    }
}
