// Menggunakan keyword 'extends' untuk mewarisi Karyawan
class Manajer extends Karyawan {
    // 1. Deklarasi variabel tambahan khusus Manajer
    double tunjangan;

    // 2. Constructor
    Manajer(String nama, double gajiPokok, double tunjangan) {
        // Menggunakan 'super' untuk memanggil constructor parent (Karyawan)
        super(nama, gajiPokok);
        this.tunjangan = tunjangan;
    }

    // 3. Method Override tampilInfo
    @Override
    void tampilInfo() {
        // Menampilkan info lengkap dalam satu baris sesuai output yang diharapkan
        // Kita bisa mengakses 'nama' dan 'gajiPokok' langsung karena protected
        System.out.println("Nama: " + nama + " | Gaji Pokok: Rp " + gajiPokok + " | Tunjangan: Rp " + tunjangan);

        // Menampilkan total pendapatan
        double total = gajiPokok + tunjangan;
        System.out.println("Total Pendapatan: Rp " + total);
    }
}