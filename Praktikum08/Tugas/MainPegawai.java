package Tugas;

public class MainPegawai {
    public static void main(String[] args) {
        Staf staf1 = new Staf("ST01", "Diyah Ramadhani", 2000000, 5, 50000);
        Sales sales1 = new Sales("SL01", "Fiza Rahmatus", 3000000, 100, 100000);

        System.out.println("===== Data Staf =====");
        staf1.tampilDataStaf();

        System.out.println("===== Data Sales =====");
        sales1.tampilDataSales();
    }
}
