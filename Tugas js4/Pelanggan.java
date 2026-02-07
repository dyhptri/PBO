public class Pelanggan {
    private String idPelanggan;
    private String namaPelanggan;
    private String alamat;
    private Pesanan pesanan;

    public Pelanggan (String idPelanggan, String namaPelanggan, String alamat) {
        this.idPelanggan = idPelanggan;
        this.namaPelanggan = namaPelanggan;
        this.alamat = alamat;
    }

    public String getIdPelanggan() {
        return idPelanggan;
    }

    public String getNamaPelanggan() {
        return namaPelanggan;
    }

    public void setNamaPelanggan(String namaPelanggan) {
        this.namaPelanggan = namaPelanggan;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    public void tambahPesanan (Pesanan pesanan) {
        this.pesanan = pesanan;
    }

    public Pesanan getPesanan() {
        return pesanan;
    }

    public String getInfo() {
        String info = "";
        info += "\nPelanggan\n";
        info += "\tID Pelanggan: " + idPelanggan;
        info += ", Nama: " + namaPelanggan;
        info += ", Alamat: " + alamat;
        info += "\n";

        if (pesanan != null) {
            info += "\nPesanan:\n" + pesanan.getInfo();
        }
        return info;
    }

}