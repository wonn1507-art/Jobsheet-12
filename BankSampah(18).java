import java.util.Scanner;
class BankSampah {
    static double[] inputSetoran(int n, Scanner sc) {
        double[] setoran = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Berat setoran nasabah ke-" + (i + 1) + " (kg): ");
            setoran[i] = sc.nextDouble();
        }
        return setoran;
    }
    static void tampilSetoran(double[] setoran) {
        System.out.println("\nDATA SETORAN NASABAH");
        for (int i = 0; i < setoran.length; i++) {
            System.out.printf("Nasabah %d: %.2f kg%n", i + 1, setoran[i]);
        }
    }
    static double totalSetoran(double[] setoran) {
        double total = 0;
        for (double berat : setoran) total += berat;
        return total;
    }
    static double hitungSaldo(double berat, double hargaPerKg) {
        double hitungSaldo = berat * hargaPerKg;
        return hitungSaldo;
    }
    static int nasabahTerbanyak(double[] setoran) {
        if (setoran.length == 0) return -1;
        int indeks = 0;
        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[indeks]) indeks = i;
        }
        return indeks;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Jumlah nasabah: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Jumlah nasabah harus lebih dari 0.");
            sc.close();
            return;
        }
        double[] data = inputSetoran(n, sc);
        tampilSetoran(data);

        System.out.println("\nSALDO SETIAP NASABAH (Rp3.000/kg)");
        for (int i = 0; i < data.length; i++) {
        double saldo = hitungSaldo(data[i], 3000);
        System.out.printf("Nasabah %d: Rp%.2f%n", i + 1, saldo);
        }

        System.out.printf("Total setoran: %.2f kg%n", totalSetoran(data));
        int terbesar = nasabahTerbanyak(data);
        System.out.printf("Setoran terbesar: Nasabah %d (%.2f kg)%n", terbesar + 1, data[terbesar]);
        
        sc.close();
    }
}
