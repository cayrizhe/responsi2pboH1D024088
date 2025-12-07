public class UjiGalaksi {
    public static void main(String[] args) {

        System.out.println("=== UJI SISTEM KENDARAAN GALAKSI ===\n");

        // ==========================================================
        // 1. PENGUJIAN PESAWAT TEMPUR
        // ==========================================================
        System.out.println("--- PESAWAT TEMPUR ---");

        // Buat objek PesawatTempur: nama "Astra-Fury", kapasitas 2, rudal 8
        PesawatTempur pesawat = new PesawatTempur("Astra-Fury", 2, 8);

        // Aktifkan mesin pesawat
        pesawat.aktifkanMesin();

        // Pesawat menjelajah 10 km (Butuh 30% energi) -> Sisa 70%
        pesawat.jelajah(10);

        // Pesawat mencoba menjelajah 30 km (Butuh 90% energi) -> Sisa energi hanya 70% -> Gagal
        pesawat.jelajah(30);

        // Pesawat menembak 3 rudal
        pesawat.tembakRudal(3);

        // Tampilkan status pesawat
        pesawat.tampilStatus();

        System.out.println(); // Jarak baris

        // ==========================================================
        // 2. PENGUJIAN KAPAL EKSPLORASI
        // ==========================================================
        System.out.println("--- KAPAL EKSPLORASI ---");

        // Buat objek KapalEksplorasi: nama "Voyager X", kapasitas 10, modulScan 4
        KapalEksplorasi kapal = new KapalEksplorasi("Voyager X", 10, 4);

        // Aktifkan mesin kapal eksplorasi
        kapal.aktifkanMesin();

        // Kapal menjelajah 15 km (Butuh 30% energi) -> Sisa 70%
        kapal.jelajah(15);

        // Kapal melakukan scanPlanet("Kepler-442b")
        kapal.scanPlanet("Kepler-442b");

        // Tampilkan status kapal
        kapal.tampilStatus();
    }
}