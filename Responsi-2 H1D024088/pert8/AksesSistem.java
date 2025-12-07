public interface AksesSistem {

    // ==========================================================
    // METHOD ABSTRAK (WAJIB)
    // ==========================================================

    void login(String pin);

    void logout();


    // ==========================================================
    // DEFAULT METHOD (OPSIONAL)
    // ==========================================================

    default String getRoleAkses() {
        return "Staff Biasa";
    }
}