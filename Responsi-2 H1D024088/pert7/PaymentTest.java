public class PaymentTest {

    public static void main(String[] args) {
        System.out.println("=== PROGRAM SISTEM PEMBAYARAN (E-WALLET) ===");

        // 1. Buat objek dari EWalletPayment
        // Data: Layanan "OVO", Saldo 150000, Mau bayar 50000
        EWalletPayment ewallet = new EWalletPayment("OVO", 150000, 50000);

        // 2. Menampilkan saldo awal
        // Menggunakan (int) agar tampilan angka bulat seperti contoh (150000)
        System.out.println("Saldo awal: " + (int)ewallet.getBalance());

        // 3. Memproses pembayaran
        System.out.println("Memproses pembayaran sebesar " + (int)ewallet.getNominalTransaksi() + "...");

        // Panggil processPayment dan simpan hasilnya
        String hasil = ewallet.processPayment();
        System.out.println(hasil);

        // 4. Menampilkan data setelah transaksi
        System.out.println("Sisa saldo: " + (int)ewallet.getBalance());
        System.out.println("Detail Transaksi: " + ewallet.getPaymentDetails());
    }
}