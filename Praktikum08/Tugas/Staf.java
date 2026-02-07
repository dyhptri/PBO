package Tugas;

public class Staf extends Pegawai {
    public int jamLembur;
    public int upahLembur;

    public Staf (String nip, String nama, int gajiPokok, int jamLembur, int upahLembur) {
        super(nip, nama, gajiPokok);
        this.jamLembur = jamLembur;
        this.upahLembur = upahLembur;
    }

    public int hitungGaji() {
        return gajiPokok + (jamLembur * upahLembur);  
    }

    public void tampilDataStaf() {
        tampilData();
        System.out.println("Jam Lembur  : " + jamLembur);
        System.out.println("Upah Lembur : " + upahLembur);
        System.out.println("Total Gaji  : " + hitungGaji());
    }
}
