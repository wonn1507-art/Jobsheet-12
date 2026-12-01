import java.util.Scanner;
public class TugasKubusLimas {
    static int luasPersegi(int s) {
        int luas = s * s;
        return luas;
    }
    static int volumeKubus(int s) {
        int volume = s * s * s;
        return volume;
    }
    static int luasPermukaanKubus(int s) {
        int luasPermukaan = 6 * luasPersegi(s);
        return luasPermukaan;
    }
    static double volumeLimasPersegi(int s, int t) {
        double luasPersegi = (double) (s * s) * (double) t / 3.0;
        return luasPersegi;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int pilih;
        do {
            System.out.println("\n     MENU BANGUN RUANG");
            System.out.println("1. Luas persegi");
            System.out.println("2. Volume kubus");
            System.out.println("3. Luas permukaan kubus");
            System.out.println("4. Volume limas persegi");
            System.out.println("0. Keluar");
            System.out.print("Pilih nomor bangun ruang yang ingin dicari : ");
            pilih = sc.nextInt();

            if (pilih >= 1 && pilih <= 4) {
                System.out.print("Masukkan panjang sisi : ");
                int s = sc.nextInt();
                switch (pilih) {
                    case 1:
                        System.out.println("Luas persegi = " + luasPersegi(s)); 
                        break;
                    case 2:
                        System.out.println("Volume kubus = " + volumeKubus(s)); 
                        break;
                    case 3:
                        System.out.println("Luas permukaan kubus = " + luasPermukaanKubus(s)); 
                        break;
                    case 4:
                        System.out.print("Masukkan tinggi limas : ");
                        int t = sc.nextInt();
                        System.out.println("Volume limas = " + volumeLimasPersegi(s,t)); 
                        break;
                }
            } else if (pilih != 0) {
                System.out.println("Pilihan tidak tersedia");
            }
        } while (pilih != 0);
        sc.close();
    }
}