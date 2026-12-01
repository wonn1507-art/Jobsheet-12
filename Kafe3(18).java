import java.util.Scanner;
class Kafe3 {
    public static int hitungTotalHarga(int pilihanMenu, int banyakItem) {
        int hargaItems[] = {15000, 20000, 22000, 12000, 10000, 18000};
        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
        return hargaTotal;
    }
    public static void Menu() {
        String[] nama = {"Kopi Hitam", "Cappuccino", "Latte", "Teh Tarik", "Roti Bakar", "Mie Goreng"};
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};
        System.out.println("        MENU KAFE  ");
        for (int i = 0; i < nama.length; i++) {
            System.out.println((i + 1) + ". " + nama[i] + " - Rp " + hargaItems[i]);
        }
    }
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in); {
        int totalBayar = 0;

        Menu();
        System.out.print("Berapa jenis menu yang dipesan? ");
        int jumlahJenis = sc.nextInt();

        for (int i = 1; i <= jumlahJenis; i++) {
            System.out.print("Nomor menu ke-" + i + ": ");
            int pilihan = sc.nextInt();
            if (pilihan < 1 || pilihan > 6) {
                System.out.println("Menu tidak tersedia");
                i--;
                continue;
            }
            System.out.print("Jumlah item: ");
            int jumlah = sc.nextInt();
            if (jumlah <= 0) {
                System.out.println("Jumlah harus lebih dari 0");
                i--;
                continue;
            }
            totalBayar += hitungTotalHarga(pilihan, jumlah);
        }
        System.out.println("Total seluruh pesanan: Rp " + totalBayar);
        sc.close();
    }
    }
}