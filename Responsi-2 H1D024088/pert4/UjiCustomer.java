public class UjiCustomer {
    public static void main(String[] args) {

        // 1. Tampilkan judul data pelanggan
        System.out.println("=== DATA CUSTOMER BELANJAKU ===");

        // 2. Buat object Customer (Budi)
        Customer cust1 = new Customer("Budi Santoso", "CST-001", 500000);

        // 3. Tampilkan info untuk Customer biasa
        System.out.println("Status: Customer Biasa");
        cust1.tampilkanInfo();

        System.out.println(); // Jarak baris

        // 4. Buat object Member (Siti)
        Member member1 = new Member("Siti Aminah", "MBR-110", 1250000, 240, "Gold");

        // 5. Tampilkan info untuk pelanggan Member
        System.out.println("Status: Member");
        member1.tampilkanInfo();
    }
}