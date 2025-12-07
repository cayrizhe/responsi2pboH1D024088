class Customer {
    // 1. Atribut
    protected String nama;
    protected String id;
    protected int totalBelanja;

    // 2. Constructor
    Customer(String nama, String id, int totalBelanja) {
        this.nama = nama;
        this.id = id;
        this.totalBelanja = totalBelanja;
    }

    // 3. Method menampilkan data dasar
    void tampilkanInfo() {
        System.out.println("Nama: " + nama + " | ID: " + id + " | Total Belanja: Rp " + totalBelanja);
    }
}