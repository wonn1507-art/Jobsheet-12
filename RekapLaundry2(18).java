import java.util.Scanner;
class RekapLaundry2 {
    static void tampilTabel(String[] nama, int[][] data) {
        System.out.printf("%-18s", "Layanan");
        for (int j = 0; j < data[0].length; j++)
            System.out.printf("%10s", "Hari ke-" + (j + 1));
        System.out.println();

        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-18s", nama[i]);
            for (int j = 0; j < data[i].length; j++)
                System.out.printf("%10d", data[i][j]);
            System.out.println();
        }
    }
    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int berat : data[idxLayanan]) total += berat;
        return total;
    }
    static int hariTersibuk(int[][] data) {
        int idx = 0, terbesar = -1;
        for (int j = 0; j < data[0].length; j++) {
            int total = 0;
            for (int i = 0; i < data.length; i++) total += data[i][j];
            if (total > terbesar) {
                terbesar = total;
                idx = j;
            }
        }
        return idx;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Jumlah layanan: ");
        int nLayanan = sc.nextInt();
        System.out.print("Jumlah hari: ");
        int nHari = sc.nextInt();

        if (nLayanan <= 0 || nHari <= 0) {
            System.out.println("Jumlah layanan dan hari harus lebih dari 0.");

            sc.close();
            return;
        }
        sc.nextLine(); // membersihkan newline
        String[] nama = new String[nLayanan];
        int[] harga = new int[nLayanan];
        int[][] data = new int[nLayanan][nHari];

        for (int i = 0; i < nLayanan; i++) {
            System.out.print("Nama layanan ke-" + (i + 1) + ": ");
            nama[i] = sc.nextLine();
            System.out.print("Harga per kg layanan " + nama[i] + ": ");
            harga[i] = sc.nextInt();

            for (int j = 0; j < nHari; j++) {
                System.out.print("Berat " + nama[i] + " hari ke-" + (j + 1) + " (kg): ");
                data[i][j] = sc.nextInt();
            }
            sc.nextLine();
        }
        System.out.println("\nTABEL REKAP LAUNDRY");
        tampilTabel(nama, data);
        int idxTerbesar = 0;
        int beratTerbesar = -1;
        int totalPendapatan = 0;

        System.out.println("\nANALISIS PER LAYANAN");
        for (int i = 0; i < nLayanan; i++) {
            int totalBerat = totalPerLayanan(data, i);
            int pendapatan = totalBerat * harga[i];
            System.out.printf("%s: %d kg, pendapatan Rp%d%n", nama[i], totalBerat, pendapatan);
            totalPendapatan += pendapatan;
            if (totalBerat > beratTerbesar) {
                beratTerbesar = totalBerat;
                idxTerbesar = i;
            }
        }

        int idxHari = hariTersibuk(data);
        System.out.println("Layanan terberat: " + nama[idxTerbesar] + " (" + beratTerbesar + " kg)");
        System.out.println("Hari tersibuk: Hari ke-" + (idxHari + 1));
        System.out.println("Total pendapatan: Rp" + totalPendapatan);
        
        sc.close();
    }
}