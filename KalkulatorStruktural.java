import java.util.Scanner;
public class KalkulatorStruktural {
    // Fungsi untuk operasi tambah
    public static double tambah(double a, double b) {
        return a + b;
    }
    // Fungsi untuk operasi kurang
    public static double kurang(double a, double b) {
        return a - b;
    }
    // Fungsi untuk operasi kali
    public static double kali(double a, double b) {
        return a * b;
    }
    // Fungsi untuk operasi bagi
    public static double bagi(double a, double b) {
        if (b == 0) {
            System.out.println("Error: Pembagian dengan nol!");
            return 0;
        }
        return a / b;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Input angka pertama
        System.out.print("Masukkan angka pertama: ");
        double angka1 = input.nextDouble();
        // Input operator
        System.out.print("Masukkan operator (+, -, *, /): ");
        char operator = input.next().charAt(0);
        // Input angka kedua
        System.out.print("Masukkan angka kedua: ");
        double angka2 = input.nextDouble();
        double hasil = 0;
        boolean valid = true;

        // Proses perhitungan berdasarkan operator
        switch (operator) {
            case '+':
                hasil = tambah(angka1, angka2);
                break;
            case '-':
                hasil = kurang(angka1, angka2);
                break;
            case '*':
                hasil = kali(angka1, angka2);
                break;
            case '/':
                hasil = bagi(angka1, angka2);
                break;
            default:
                System.out.println("Operator tidak valid!");
                valid = false;
        }

        // Output hasil
        if (valid) {
            System.out.println("Hasil: " + hasil);
        }
    }
}