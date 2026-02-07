import java.util.ArrayList;

public class Pesanan {
    private String idPesanan;
    private String tanggal;
    public ArrayList<Produk> daftarProduk;

    public Pesanan(String idPesanan, String tanggal) {
        this.idPesanan = idPesanan;
        this.tanggal = tanggal;
        this.daftarProduk = new ArrayList<Produk>();
    }

    public String getIdPesanan() {
        return idPesanan;
    }

    public String getTanggal() {
        return tanggal;
    }

    public void setTanggal(String tanggal) {
        this.tanggal = tanggal;
    }
    
    public ArrayList<Produk> getDaftarProduk() {
        return daftarProduk;
    }

    public void setDaftarProduk(ArrayList<Produk> daftarProduk){
        this.daftarProduk = daftarProduk;
    }

    public double hitungTotal() {
        double total = 0;
        for (Produk p : daftarProduk) {
            total += p.getHarga();
        }
        return total;
    }

    public String getInfo() {
        String info = "";
        info += "\tID Pesanan: " + idPesanan;
        info += ", Tanggal: " + tanggal;
        info += "\nDaftar Produk\n";

        for (Produk p : daftarProduk) {
            info += " - " + p.getInfo() + "\n";
        }
        info += "Total: " + hitungTotal();
        return info;
    }
}
