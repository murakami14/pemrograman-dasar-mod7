public class Produk {
    String nama;
    int harga = 0;
    int stok = 0;
    
    public Produk(String nama) {
        this.nama = nama;
    }

    public Produk(String nama, int harga) {
        this.nama = nama;
        this.harga = harga;
    }

    public Produk(String nama, int harga, int stok) {
        this.nama = nama;
        this.harga = harga;
        this.stok = stok;
    }

    public double hitungTotal(int jumlah) {
        return harga * jumlah;
    }

    public double hitungTotal(int jumlah, double diskonPersen) {
        return (double) harga * jumlah * (100 - diskonPersen) / 100;
    }

    public void cetak() {
        System.out.println("Nama  : " + nama);
        System.out.println("Harga : " + harga);
        System.out.println("Stok  : " + stok);
    }
}