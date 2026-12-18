public class Kendaraan {
    String merk, warna;
    int tahun;
    
    public Kendaraan() {
        this.merk = "Belum diisi";
        this.warna = "-";
        this.tahun = 0;
    }

    public Kendaraan(String merk, String warna, int tahun) {
        this.merk = merk;
        this.warna = warna;
        this.tahun = tahun;
    }

    void tampil() {
        System.out.println("Merk  : " + merk);
        System.out.println("Warna : " + warna);
        System.out.println("Tahun : " + tahun);
    }
}