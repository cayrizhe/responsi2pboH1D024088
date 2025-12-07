class Karyawan {
    // 1. Deklarasi variabel (state) dengan akses protected
    protected String nama;
    protected double gajiPokok;

    // 2. Constructor
    Karyawan(String nama, double gajiPokok) {
        this.nama = nama;
        this.gajiPokok = gajiPokok;
    }

    // 3. Method menampilkan info dasar
    void tampilInfo() {
        System.out.println("Nama: " + nama + " | Gaji Pokok: Rp " + gajiPokok);
    }
}