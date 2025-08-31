public class AccountTest3 {
    public class AccountTest {
    public static void main(String[] args) {
        // Demo 1: Obligasi dengan term 15 bulan
        Bond bond = new Bond("Tabungan A", 1_000_000, 15);
        for (int i = 0; i < 17; i++) { // lebihkan agar terlihat pesan "Bond Matured"
            System.out.println("--- Month " + (i + 1) + " ---");
            bond.earnInterest();
        }

        // Demo 2: contoh term tidak valid
        Bond invalid = new Bond("Invalid", 500_000, 75);
        invalid.earnInterest();
    }
}

}
