public class MainProduk {
    public static void main(String[] args) {
        Produk p1 = new Produk("Pensil");
        System.out.println("Constructor 1 (nama) :");
        p1.cetak();

        System.out.println("-----------------");
        Produk p2 = new Produk("Buku Tulis", 5000);
        System.out.println("Constructor 2 (nama, harga) :");
        p2.cetak();
        System.out.println("Total 4 buah : " + p2.hitungTotal(4));

        System.out.println("-----------------");
        Produk p3 = new Produk("Pulpen", 3000, 100);
        System.out.println("Constructor 3 (nama, harga, stok) :");
        p3.cetak();
        System.out.println("Total 10 buah, diskon 10% : " + p3.hitungTotal(10, 10));
    }
}