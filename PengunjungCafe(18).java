class PengunjungCafe {
    public static void main(String[] args) {
        daftarPengunjung("Ali", "Budi", "Citra");
        int total1 = hitungTotalBelanja(10000);
        int total2 = hitungTotalBelanja(10000, 15000, 20000);
        int total3 = hitungTotalBelanja(5000, 10000, 15000, 20000, 25000);

        System.out.println("\n     HASIL TOTAL BELANJA ");
        System.out.println("Total 1 argumen: Rp" + total1);
        System.out.println("Total 3 argumen: Rp" + total2);
        System.out.println("Total 5 argumen: Rp" + total3);
    }
    static void daftarPengunjung(String... namaPengunjung) {
        System.out.println("Daftar Nama Pengunjung:");

        for (int i = 0; i < namaPengunjung.length; i++) {
            System.out.println((i + 1) + ". " + namaPengunjung[i]);
        }
    }
    static int hitungTotalBelanja(int... harga) {
        int total = 0;
        for (int nilai : harga) {
            total += nilai;
        }
        return total;
    }
}
