import java.util.Scanner;
class Kafe3 {
    public static void Menu() {
        System.out.println("     MENU RESTO KAFE ");
        System.out.println("1. Kopi Hitam - Rp 15.000");
        System.out.println("2. Cappuccino - Rp 20.000");
        System.out.println("3. Latte - Rp 22.000");
        System.out.println("4. Teh Tarik - Rp 12.000");
        System.out.println("5. Roti Bakar - Rp 10.000");
        System.out.println("6. Mie Goreng - Rp 18.000");
    }
    public static int hitungTotalHargaNoAbsen(int pilihanMenu, int banyakItem) {
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};
        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
        return hargaTotal;
    }
    public static double hitungDiskon(
        int total, String kodePromo, boolean isMember) {
        double persenDiskon = 0;
        if (kodePromo.equalsIgnoreCase("DISKON50")) {
            persenDiskon += 0.50;
        } else if (kodePromo.equalsIgnoreCase("DISKON30")) {
            persenDiskon += 0.30;
        } else if (!kodePromo.equals("-")) {
            System.out.println("Kode promo invalid");
        }

        if (isMember) {
            persenDiskon += 0.10;
        }
        if (persenDiskon > 1.0) {
            persenDiskon = 1.0;
        }
        return total * persenDiskon;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Menu();

        System.out.print("Masukkan nomor menu: ");
        int pilihanMenu = sc.nextInt();
        System.out.print("Masukkan jumlah item: ");
        int banyakItem = sc.nextInt();
        int totalHarga = hitungTotalHargaNoAbsen(pilihanMenu, banyakItem);

        sc.nextLine();

        System.out.print("Masukkan kode promo ((-) jika tidak ada): ");
        String kodePromo = sc.nextLine();
        System.out.print("Apakah Anda member? (y/n): ");
        String jawabanMember = sc.nextLine();
        boolean isMember = jawabanMember.equalsIgnoreCase("y");
        double diskon = hitungDiskon(totalHarga, kodePromo, isMember);
        double totalBayar = totalHarga - diskon;
        System.out.println("\n===== RINCIAN PEMBAYARAN =====");
        System.out.println("Total harga : Rp " + totalHarga);
        System.out.println("Diskon      : Rp " + diskon);
        System.out.println("Total bayar : Rp " + totalBayar);

        sc.close();
    }
}
