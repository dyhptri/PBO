public class MainToko {
    public static void main(String[] args) {
        Produk p1 = new Produk("P001", "Nasi Goreng", 12000);
        Produk p2 = new Produk("P002", "Es Teler", 10000);
        Produk p3 = new Produk("P003", "Gorengan", 6000);

        Pesanan pesanan1 = new Pesanan("PS001", "24-09-2025");
        pesanan1.daftarProduk.add(p1);
        pesanan1.daftarProduk.add(p2);
        pesanan1.daftarProduk.add(p3);

        Pelanggan pelanggan1 = new Pelanggan("C001", "Diyah Ramadhani", "Bandung");
        pelanggan1.tambahPesanan(pesanan1);

        System.out.println(pelanggan1.getInfo());
    }
}