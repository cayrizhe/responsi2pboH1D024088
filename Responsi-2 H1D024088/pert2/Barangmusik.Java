class BarangMusik {
    // 1. Deklarasi variabel/state
    String kode;
    String nama;
    double harga;
    int stok;

    // 2. Constructor Overloading

    // Cara pertama: Hanya kode dan nama (harga 0, stok 0)
    BarangMusik(String kode, String nama) {
        this.kode = kode;
        this.nama = nama;
        this.harga = 0.0;
        this.stok = 0;
    }

    // Cara kedua: Kode, nama, harga (stok 0)
    BarangMusik(String kode, String nama, double harga) {
        this.kode = kode;
        this.nama = nama;
        this.harga = harga;
        this.stok = 0;
    }

    // Cara ketiga: Data lengkap
    BarangMusik(String kode, String nama, double harga, int stok) {
        this.kode = kode;
        this.nama = nama;
        this.harga = harga;
        this.stok = stok;
    }

    // 3. Method mengubah harga
    void ubahHarga(double hargaBaru) {
        this.harga = hargaBaru;
    }

    // 4. Method menambah stok
    void tambahStok(int jumlah) {
        this.stok = this.stok + jumlah;
    }

    // 5. Method menampilkan informasi
    void tampilInfo() {
        // Format: Alat musik [nama] | Kode: [kode] | Harga: Rp [harga] | Stok: [stok] unit
        System.out.println("Alat musik " + nama + " | Kode: " + kode + " | Harga: Rp " + harga + " | Stok: " + stok + " unit");
    }
}