class PengunjungCafe {
    public static void main(String[] args) {
        daftarPengunjung(5, "Ali", "Budi", "Citra");
    }
    static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {
        System.out.println("Nomor Meja: " + nomorMeja);
        System.out.println("Daftar Nama Pengunjung:");

        for (int i = 0; i < namaPengunjung.length; i++) {
            System.out.println((i + 1) + ". " + namaPengunjung[i]);
        }
    }
}
