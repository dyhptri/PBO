package Tugas;
public class Rumah extends Bangunan {
    public int jumlahKamar;
    
    public Rumah() {

    }

    public Rumah(String nama, String alamat, int tahunDibangun, int jumlahKamar) {
        super(nama, alamat, tahunDibangun);
        this.jumlahKamar = jumlahKamar;
    }

    public void tampilkanBangunan() {
        super.tampilkanBangunan();
        System.out.println("Jumlah Kamar: " + jumlahKamar);
    }

    public void tampilkanRumah() {
        System.out.println("Ini adalah rumah dengan " + jumlahKamar + " kamar.");
    }

    public void renovasi(int tambah) {
        jumlahKamar += tambah;
        System.out.println("Jumlah lantai setelah ditambah: " + jumlahKamar);
    }
}
