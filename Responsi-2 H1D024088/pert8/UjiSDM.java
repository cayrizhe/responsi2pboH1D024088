public class UjiSDM {
    public static void main(String[] args) {

        System.out.println("=== PENGUJIAN PROGRAMMER MAGANG ===");

        // 1. BUAT OBJEK ProgrammerMagang
        ProgrammerMagang andi = new ProgrammerMagang("Andi", 50000.0, "1234");

        // 2. PENGUJIAN METODE BERURUTAN

        // Hitung gaji (akan otomatis print hasilnya sesuai implementasi method)
        andi.hitungGaji(160);

        // Cek status cuti (harus di-print manual karena method hanya return String)
        System.out.println("Status Cuti: " + andi.getStatusCuti());

        // Tes Login Gagal
        andi.login("9999");

        // Tes Login Berhasil
        andi.login("1234");

        // Cek Role Akses
        System.out.println("Role Akses: " + andi.getRoleAkses());

        // Perpanjang Kontrak
        andi.perpanjangKontrak(6);

        // Logout
        andi.logout();
    }
}