package Tugas;
public class Bangunan {
    public String nama;
    public String alamat;
    public int tahunDibangun;

    public Bangunan() {

    }

    public Bangunan (String nama, String alamat, int tahunDibangun) {
        this.nama = nama;
        this.alamat = alamat;
        this.tahunDibangun = tahunDibangun;
    }

    public String getInfo() {
        String info = "";
        info += "Nama Bangunan      : " + nama + "\n";
        info += "Alamat Bangunan    : " + alamat + "\n";
        info += "Tahun Dibangun     : " + tahunDibangun + "\n";

        return info;
    }

    public void tampilkanBangunan() {
        System.out.println(getInfo());
    }

    public void hitungUsia(int tahunSekarang) {
        int usia = tahunSekarang - tahunDibangun;
        System.out.println("Usia bangunan: " + usia + " tahun");
    }
}
