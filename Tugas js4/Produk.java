public class Produk {
    private String idProduk;
    private String namaProduk;
    private int harga;

    public Produk(String idProduk, String namaProduk, int harga) {
        this.idProduk = idProduk;
        this.namaProduk = namaProduk;
        this.harga = harga;
    }

    public String getIdProduk() {
        return idProduk;
    }

    public String getNamaProduk() {
        return namaProduk;
    }

    public void setNamaProduk(String namaProduk) {
        this.namaProduk = namaProduk;
    }

    public double getHarga() {
        return harga;
    }

    public void setHarga(int harga) {
        this.harga = harga;
    }

    public String getInfo() {
        return "ID Produk: " + idProduk + ", Nama: " + namaProduk + ", Harga: " + harga;
    }
}
