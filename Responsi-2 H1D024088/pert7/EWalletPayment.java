public class EWalletPayment implements PaymentMethod {

    // Atribut yang diperlukan
    private String namaLayanan;
    private double saldo;
    private double nominalTransaksi;

    // Konstanta biaya admin (agar sesuai output: 150000 - 50000 - 2000 = 98000)
    private final double BIAYA_ADMIN = 2000.0;

    // Constructor untuk mengisi nilai atribut awal
    public EWalletPayment(String namaLayanan, double saldoAwal, double nominalTransaksi) {
        this.namaLayanan = namaLayanan;
        this.saldo = saldoAwal;
        this.nominalTransaksi = nominalTransaksi;
    }

    // Implementasi Method: getTransactionFee
    @Override
    public double getTransactionFee() {
        return BIAYA_ADMIN;
    }

    // Implementasi Method: getBalance
    @Override
    public double getBalance() {
        return saldo;
    }

    // Implementasi Method: processPayment
    @Override
    public String processPayment() {
        // Hitung total bayar = nominal + biaya admin
        double totalBayar = nominalTransaksi + getTransactionFee();

        // Pengecekan saldo
        if (saldo >= totalBayar) {
            saldo = saldo - totalBayar; // Kurangi saldo
            return "Pembayaran berhasil!";
        } else {
            return "Pembayaran gagal! Saldo tidak cukup.";
        }
    }

    // Implementasi Method: getPaymentDetails
    @Override
    public String getPaymentDetails() {
        return "Pembayaran dilakukan melalui " + namaLayanan;
    }

    // Getter tambahan untuk nominal (opsional, untuk display di main)
    public double getNominalTransaksi() {
        return nominalTransaksi;
    }
}