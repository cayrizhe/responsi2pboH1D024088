public interface PaymentMethod {

    // Method abstract untuk memproses pembayaran
    // Mengembalikan String status (Berhasil/Gagal)
    String processPayment();

    // Mengembalikan informasi pembayaran
    String getPaymentDetails();

    // Mengembalikan biaya transaksi (fee)
    double getTransactionFee();

    // Mengembalikan saldo saat ini
    double getBalance();
}