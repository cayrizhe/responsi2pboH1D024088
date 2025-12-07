class UjiPengguna {
    public static void main(String[] args) {
        // 1. Buat objek pengguna
        Pengguna p = new Pengguna();
        
        // 2. Isi data sesuai Data Uji Coba
        p.umur = 25;
        p.berat = 60;
        p.tinggi = 170;

        // 3. Panggil method tampilInfo
        p.tampilInfo();

        // 4. Tampilkan demonstrasi tentang konstanta final
        System.out.println("\n--- Demonstrasi Konstanta Final ---");
        System.out.println("Nilai faktor aktivitas: " + p.faktorAktivitas);
        System.out.println("Faktor aktivitas bersifat final (konstan)");
        System.out.println("Artinya nilai ini tidak bisa diubah setelah diinisialisasi");
        
        System.out.println("\nJika kita mencoba menulis:");
        System.out.println("p.faktorAktivitas = 1.5;");
        
        System.out.println("\nMaka compiler akan menolak dengan error:");
        System.out.println("'cannot assign a value to final variable faktorAktivitas'");
        
        // Uncomment baris di bawah ini untuk membuktikan error:
        // p.faktorAktivitas = 1.5; 
    }
}