class RekapLaundry1 {
    static final String[] layanan = {"Cuci Kering", "Cuci Setrika", "Setrika Saja", "Express"};
    static final int[] harga = {6000, 8000, 5000, 12000};
    static final String[] hari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};
    static int[][] inputData() {
    return new int[][] {{12, 15, 10, 18, 20, 25},{20, 18, 22, 15, 30, 35},{8, 5, 10, 7, 6, 12},{3, 6, 2, 5, 8, 10}};
    }
    static void tampilTabel(int[][] data) {
        System.out.printf("%-18s", "Layanan");
        for (String h : hari) System.out.printf("%8s", h);
        System.out.println();
        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-18s", layanan[i]);
            for (int j = 0; j < data[i].length; j++)
                System.out.printf("%8d", data[i][j]);
            System.out.println();
        }
    }
    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int berat : data[idxLayanan]) total += berat;
        return total;
    }
    static int hariTersibuk(int[][] data) {
        int indeksTerbesar = 0;
        int totalTerbesar = -1;
        for (int j = 0; j < data[0].length; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) totalHari += data[i][j];
            if (totalHari > totalTerbesar) {
                totalTerbesar = totalHari;
                indeksTerbesar = j;
            }
        }
        return indeksTerbesar;
    }
    static void tampilAnalisis(int[][] data) {
        int indeksLayananTerbesar = 0;
        int totalBeratTerbesar = -1;
        int totalPendapatan = 0;

        System.out.println("\nTOTAL BERAT DAN PENDAPATAN");
        for (int i = 0; i < data.length; i++) {
            int totalBerat = totalPerLayanan(data, i);
            int pendapatan = totalBerat * harga[i];
            System.out.printf("%s: %d kg | Rp%d%n", layanan[i], totalBerat, pendapatan);
            totalPendapatan += pendapatan;
            if (totalBerat > totalBeratTerbesar) {
                totalBeratTerbesar = totalBerat;
                indeksLayananTerbesar = i;
            }
        }
        System.out.println("Layanan dengan berat tertinggi: " + layanan[indeksLayananTerbesar] + " (" + totalBeratTerbesar + " kg)");
        int idxHari = hariTersibuk(data);
        System.out.println("Hari tersibuk: " + hari[idxHari]);
        System.out.println("Total pendapatan 6 hari: Rp" + totalPendapatan);
    }
    public static void main(String[] args) {
        int[][] data = inputData();
        tampilTabel(data);
        tampilAnalisis(data);
    }
}

