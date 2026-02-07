import java.time.LocalDate;
import java.util.ArrayList;

public class Pasien {
    private String noRekamMedis;
    private String nama;
    private ArrayList<Kosultasi> riwayatKonsultasi;

    
    public String getNoRekamMedis() {
        return noRekamMedis;
    }
    
    public void setNoRekamMedis(String noRekamMedis) {
        this.noRekamMedis = noRekamMedis;
    }

    public String getNama() {
        return nama;
    }
    
    public void setNama(String nama) {
        this.nama = nama;
    }

    public Pasien (String noRekamMedis, String nama) {
        this.noRekamMedis = noRekamMedis;
        this.nama = nama;
        this.riwayatKonsultasi = new ArrayList<Kosultasi>();
    }

    public void tambahKonsultasi (LocalDate tanggal, Pegawai dokter, Pegawai perawat) {
        Kosultasi konsultasi = new Kosultasi();
        konsultasi.setTanggal(tanggal);
        konsultasi.setDokter(dokter);
        konsultasi.setPerawat(perawat);
        riwayatKonsultasi.add(konsultasi);

    }

    public String getInfo() {
        String info = "";
        info += "No Rekam Medis     : " + this.noRekamMedis + "\n";
        info += "Nama               : " + this.nama + "\n";
        
        if (!riwayatKonsultasi.isEmpty()) {
            info += "Riwayat konsultasi : \n";
            
            for (Kosultasi konsultasi : riwayatKonsultasi) {
                info += konsultasi.getInfo();
            }
        } else {
            info += "Belum ada riwayat konsultasi";
        }
        
        info += "\n";
        
        
        return info;
    }
}
