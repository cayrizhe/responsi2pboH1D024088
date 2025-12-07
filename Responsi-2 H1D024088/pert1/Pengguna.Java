class Pengguna {
    // State (variabel)
    int umur;
    double berat;
    double tinggi;
    // Konstanta faktorAktivitas (final)
    final double faktorAktivitas = 1.2; 
    
    // Method Fungsi: Mengembalikan nilai desimal
    double hitungBMI() {
        double tinggiMeter = tinggi / 100.0;
        return berat / (tinggiMeter * tinggiMeter);
    }

    // Method Prosedur: Menampilkan output langsung
    void tampilKategori() {
        double bmi = hitungBMI();
        if (bmi < 18.5) {
            System.out.println("Kategori: Kurus");
        } else if (bmi < 25) {
            System.out.println("Kategori: Normal");
        } else {
            System.out.println("Kategori: Obesitas");
        }
    }

    // Method Fungsi: Mengembalikan nilai desimal
    double hitungKalori() {
        return berat * faktorAktivitas * 10;
    }

    // Method Prosedur: Menampilkan semua info
    void tampilInfo() {
        System.out.println("=== Informasi Kesehatan Pengguna ===");
        System.out.println("Umur: " + umur + " tahun");
        System.out.println("Berat: " + berat + " kg");
        System.out.println("Tinggi: " + tinggi + " cm");
        // Menggunakan printf agar format desimal rapi (2 angka di belakang koma)
        System.out.printf("BMI: %.2f\n", hitungBMI()); 
        tampilKategori();
        // Casting ke (int) agar tampilan sesuai contoh "720" bukan "720.0"
        System.out.println("Kebutuhan Kalori: " + (int)hitungKalori() + " kal/hari");
        System.out.println("====================================");
    }
}