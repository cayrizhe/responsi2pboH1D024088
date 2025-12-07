class Member extends Customer {
    // 1. Atribut tambahan
    int poin;
    String level;

    // 2. Constructor dengan super
    Member(String nama, String id, int totalBelanja, int poin, String level) {
        // Wajib memanggil constructor parent terlebih dahulu
        super(nama, id, totalBelanja);
        // Baru inisialisasi atribut milik sendiri
        this.poin = poin;
        this.level = level;
    }

    // 3. Override method tampilkanInfo
    @Override
    void tampilkanInfo() {
        // Panggil method tampilkanInfo milik parent (Customer)
        super.tampilkanInfo();

        // Tampilkan data tambahan khusus member
        System.out.println("Poin Reward: " + poin + " | Level: " + level);
    }
}