class HitungBalok {
    public static void main(String[] args) {
        int p = 4;
        int l = 3;
        int t = 5;
        int L = hitungLuas(p, l);
        System.out.println(
            "Luas Persegi Panjang adalah " + L);
        int vol = hitungVolume(p, l, t);
        System.out.println("Volume Balok adalah " + vol);
    }
    static int hitungLuas(int pjg, int lb) {
        int luas = pjg * lb;
        return luas;
    }
    static int hitungVolume(int tinggi, int a, int b) {
        int volume = hitungLuas(a, b) * tinggi;
        return volume;
    }
}