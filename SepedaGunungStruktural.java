public class SepedaGunungStruktural {

    // Fungsi untuk menambah kecepatan (kayuh)
    public static int kayuh(int kecepatan) {
        return kecepatan + 5;
    }

    // Fungsi untuk mengurangi kecepatan (rem)
    public static int rem(int kecepatan) {
        if (kecepatan >= 5) {
            return kecepatan - 5;
        } else {
            return 0;
        }
    }

    public static void main(String[] args) {
        // Deklarasi dan inisialisasi 10 objek Sepeda Gunung
        String sepeda1_warna = "Merah";
        String sepeda1_merk = "Polygon";
        int sepeda1_kecepatan = 10;

        String sepeda2_warna = "Hitam";
        String sepeda2_merk = "United";
        int sepeda2_kecepatan = 15;

        String sepeda3_warna = "Biru";
        String sepeda3_merk = "Pacific";
        int sepeda3_kecepatan = 20;

        String sepeda4_warna = "Hijau";
        String sepeda4_merk = "Trek";
        int sepeda4_kecepatan = 25;

        String sepeda5_warna = "Putih";
        String sepeda5_merk = "Giant";
        int sepeda5_kecepatan = 30;

        String sepeda6_warna = "Kuning";
        String sepeda6_merk = "Specialized";
        int sepeda6_kecepatan = 12;

        String sepeda7_warna = "Abu-abu";
        String sepeda7_merk = "Santa Cruz";
        int sepeda7_kecepatan = 18;

        String sepeda8_warna = "Coklat";
        String sepeda8_merk = "Cannondale";
        int sepeda8_kecepatan = 22;

        String sepeda9_warna = "Orange";
        String sepeda9_merk = "Scott";
        int sepeda9_kecepatan = 28;

        String sepeda10_warna = "Ungu";
        String sepeda10_merk = "Bianchi";
        int sepeda10_kecepatan = 35;

        // Contoh penggunaan fungsi untuk Sepeda1
        System.out.println("=== Sepeda 1 ===");
        System.out.println("Merk   : " + sepeda1_merk);
        System.out.println("Warna  : " + sepeda1_warna);
        System.out.println("Kecepatan awal : " + sepeda1_kecepatan + " km/jam");

        sepeda1_kecepatan = kayuh(sepeda1_kecepatan);
        System.out.println("Setelah dikayuh : " + sepeda1_kecepatan + " km/jam");

        sepeda1_kecepatan = rem(sepeda1_kecepatan);
        System.out.println("Setelah direm   : " + sepeda1_kecepatan + " km/jam");
    }
}
