class analisisMesin {
    public static void main(String[] args) {

        // 1. Buat array untuk menyimpan berbagai jenis mesin
        defaultMesin[] inventaris = new defaultMesin[5];

        // 2. Isi array sesuai data uji
        // Index 0: Motor
        inventaris[0] = new mesinMotor("Honda Supra X", 125, "Bebek");
        // Index 1: Traktor
        inventaris[1] = new mesinTraktor("Kubota MX5200", 520, 5.0);
        // Index 2: Traktor Listrik
        inventaris[2] = new mesinTraktorListrik("EcoTrac Z900", 300, 4.2, 70);
        // Index 3: Motor
        inventaris[3] = new mesinMotor("Yamaha R25", 250, "Sport");
        // Index 4: Traktor Listrik
        inventaris[4] = new mesinTraktorListrik("Volta FarmX", 200, 3.5, 80);

        System.out.println("=== DATA MESIN MEGATECH ===");

        // 3. Loop untuk menampilkan info, kategori, dan performa
        for (int i = 0; i < inventaris.length; i++) {
            inventaris[i].tampilInfo();
            System.out.println("Kategori: " + inventaris[i].kategoriMesin());
            System.out.println("Performa: " + inventaris[i].nilaiPerforma());
            System.out.println(); // Spasi antar item
        }

        System.out.println("=== SUARA MESIN ===");
        // 4. Loop suara dengan downcasting (instanceof)
        for (defaultMesin m : inventaris) {
            if (m instanceof mesinMotor) {
                ((mesinMotor) m).suaraMesin();
            } else if (m instanceof mesinTraktorListrik) {
                // Cek Traktor Listrik DULU sebelum Traktor biasa karena Traktor Listrik juga merupakan Traktor
                ((mesinTraktorListrik) m).suaraMesin();
            } else if (m instanceof mesinTraktor) {
                ((mesinTraktor) m).suaraMesin();
            }
        }

        System.out.println("\n=== MESIN PERFORMA TERTINGGI ===");
        // 5. Cari performa tertinggi
        defaultMesin terbaik = inventaris[0];
        for (int i = 1; i < inventaris.length; i++) {
            if (inventaris[i].nilaiPerforma() > terbaik.nilaiPerforma()) {
                terbaik = inventaris[i];
            }
        }
        System.out.println(terbaik.namaMesin + " -> " + terbaik.nilaiPerforma());

        System.out.println("\n=== TOP 3 MESIN TERBAIK ===");
        // 6. Sorting (Bubble Sort Sederhana) Descending
        for (int i = 0; i < inventaris.length - 1; i++) {
            for (int j = 0; j < inventaris.length - i - 1; j++) {
                if (inventaris[j].nilaiPerforma() < inventaris[j + 1].nilaiPerforma()) {
                    // Swap
                    defaultMesin temp = inventaris[j];
                    inventaris[j] = inventaris[j + 1];
                    inventaris[j + 1] = temp;
                }
            }
        }

        // Tampilkan 3 teratas
        for (int i = 0; i < 3; i++) {
            System.out.println((i + 1) + ". " + inventaris[i].namaMesin + " -> " + inventaris[i].nilaiPerforma());
        }
    }
}