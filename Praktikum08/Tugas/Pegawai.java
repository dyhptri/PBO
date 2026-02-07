package Tugas;

public abstract class Pegawai {
    public String nip;
    public String nama;
    public int gajiPokok;
   
    public Pegawai(String nip, String nama, int gajiPokok) {
        this.nip = nip;
        this.nama = nama;
        this.gajiPokok = gajiPokok;
    }

    public void tampilData() {
        System.out.println("NIP         : " + nip);
        System.out.println("Nama        : " + nama);
        System.out.println("Gaji Pokok  : " + gajiPokok);
    }

    public abstract int hitungGaji();

}
