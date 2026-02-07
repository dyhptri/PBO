package Tugas;

public class Sales extends Pegawai {
    public int penjualan;
    public int komisi;

    public Sales(String nip, String nama, int gajiPokok, int penjualan, int komisi) {
        super(nip, nama, gajiPokok);
        this.penjualan = penjualan;
        this.komisi = komisi;
    }

    public int hitungGaji() {
        return gajiPokok + (penjualan * komisi);
    }

    public void tampilDataSales() {
        tampilData();
        System.out.println("Penjualan   : " + penjualan);
        System.out.println("Komisi      :" + komisi);
    }
}
