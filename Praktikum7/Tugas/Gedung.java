package Tugas;
public class Gedung extends Bangunan {
    public int jumlahLantai;

    public Gedung() {

    }

    public Gedung(String nama, String alamat, int tahunDibangun, int jumlahLantai) {
        super(nama, alamat, tahunDibangun);
        this.jumlahLantai = jumlahLantai;
    }

    public void tampilkanBangunan() {
        super.tampilkanBangunan();
        System.out.println("Jumlah Lantai: " + jumlahLantai);
    }

    public void tampilkanGedung() {
        System.out.println("Ini adalah gedung dengan " + jumlahLantai + " lantai.");
    }

    public void tambahLantai(int lantaiBaru) {
        jumlahLantai += lantaiBaru;
        System.out.println("Jumlah lantai setelah ditambah: " + jumlahLantai);
    }
}

