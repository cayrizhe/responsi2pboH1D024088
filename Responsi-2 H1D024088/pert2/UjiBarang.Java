class UjiBarang {
    public static void main(String[] args) {
        // 1. Buat objek barang pertama gitar (Constructor 1)
        BarangMusik gitar = new BarangMusik("GTR-001", "Gitar Akustik Yamaha");

        // 2. Atur harga gitar
        gitar.ubahHarga(1500000);

        // 3. Tambah stok gitar
        gitar.tambahStok(5);

        // 4. Buat objek drum (Constructor 3 - Data Lengkap)
        BarangMusik drum = new BarangMusik("DRM-001", "Drum Set Pearl", 8500000, 3);

        // 5. Tampilkan informasi kedua barang
        System.out.println("=== INVENTARIS TOKO NADAKITA ===");
        gitar.tampilInfo();
        drum.tampilInfo();
    }
}