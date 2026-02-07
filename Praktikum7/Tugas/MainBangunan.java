package Tugas;
public class MainBangunan {
    public static void main(String[] args) {
        Gedung gedung1 = new Gedung("Gedung Serbaguna", "Jl. Merdeka No. 10", 2010, 5);
        Rumah rumah1 = new Rumah("Rumah Hijau", "Jl. Melati No. 25", 2015, 3);

        System.out.println("=== Informasi Gedung ===");
        gedung1.tampilkanBangunan();     
        gedung1.tampilkanGedung();       
        gedung1.hitungUsia(2025);        

        System.out.println("\n=== Informasi Rumah ===");
        rumah1.tampilkanBangunan();      
        rumah1.tampilkanRumah();        
        rumah1.hitungUsia(2025);       

        System.out.println("\n=== Aksi Tambahan ===");
        gedung1.tambahLantai(2);         
        rumah1.renovasi(1);              
    }
}