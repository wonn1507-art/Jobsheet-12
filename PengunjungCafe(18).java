class PengunjungCafe {
    public static void main(String[] args) {
        String[] tamu = {"Ali", "Budi", "Citra"};
        daftarPengunjung(tamu);
    }
    static void daftarPengunjung(String... namaPengunjung) {
        System.out.println("Daftar Nama Pengunjung:");
        int nomor = 1;

        for (String nama : namaPengunjung) {
            System.out.println(nomor + ". " + nama);
            nomor++;
        }
    }
}
