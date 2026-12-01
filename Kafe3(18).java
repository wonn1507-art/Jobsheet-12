import java.util.Scanner;
class Kafe3 {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in); {
       
        System.out.print("Masukkan nomor menu yang ingin Anda pesan : ");
        int pilihanMenu = sc.nextInt();
        System.out.print("Masukkan jumlah item yang ingin Anda pesan : ");
        int banyakItem = sc.nextInt();
        int totalBayar = hitungTotalHarga(pilihanMenu, banyakItem);
        System.out.println("Total harga yang harus dibayar: Rp." + totalBayar);
        }
    }
    public static void Menu(String namaPelanggan, boolean isMember) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");
        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }

        System.out.println("\n     Menu Resto Kafe");
        System.out.println("1. Kopi Hitam - Rp.15.000");
        System.out.println("2. Cappuccino - Rp.20.000");
        System.out.println("3. Latte - Rp.22.000");
        System.out.println("4. Teh Tarik - Rp.12.000");
        System.out.println("5. Roti Bakar - Rp.10.000");
        System.out.println("6. Mie Goreng - Rp.18.000");
        System.out.println("\nSilahkan pilih menu yang Anda inginkan.");
    }
    public static int hitungTotalHarga(int pilihanMenu, int banyakItem) {
        int hargaItems[] = {15000, 20000, 22000, 12000, 10000, 18000};
        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
        return hargaTotal;
    }
}