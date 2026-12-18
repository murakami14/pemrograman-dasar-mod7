public class MainKendaraan {
    public static void main(String[] args) {
        Kendaraan k1 = new Kendaraan();
        System.out.println("Constructor tanpa parameter :");
        k1.tampil();

        System.out.println("-----------------");
        Kendaraan k2 = new Kendaraan("Honda", "Hitam", 2022);
        System.out.println("Constructor dengan parameter :");
        k2.tampil();
    }
}