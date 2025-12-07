class mesinMotor extends defaultMesin {
    // Variabel khusus mesin motor
    String tipeMotor;

    // Constructor
    mesinMotor(String nama, int hp, String tipe) {
        super(nama, hp);
        this.tipeMotor = tipe;
    }

    @Override
    void tampilInfo() {
        // Format: Mesin Motor [nama] | Tipe: [tipe] | Tenaga: [hp] HP
        System.out.println("Mesin Motor " + namaMesin + " | Tipe: " + tipeMotor + " | Tenaga: " + tenagaHP + " HP");
    }

    @Override
    double nilaiPerforma() {
        return tenagaHP * 1.2;
    }

    @Override
    String kategoriMesin() {
        return "Mesin Motor";
    }

    // Method unik
    void suaraMesin() {
        System.out.println("Brummm! Mesin motor menyala!");
    }
}