public interface KaryawanKontrak {

    // ==========================================================
    // METHOD ABSTRAK (WAJIB)
    // ==========================================================

    // Menghitung total gaji
    double hitungGaji(int jamKerja);

    // Mencatat perpanjangan kontrak
    void perpanjangKontrak(int durasiBulan);


    // ==========================================================
    // DEFAULT METHOD (OPSIONAL)
    // ==========================================================

    // Mengembalikan status cuti standar
    default String getStatusCuti() {
        return "Tersedia 12 hari";
    }
}