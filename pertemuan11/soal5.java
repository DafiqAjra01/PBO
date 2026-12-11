package pertemuan11;



import java.util.Scanner;

public class soal5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan angka a: ");
                int a = sc.nextInt();

                System.out.print("Masukkan angka b: ");
                int b = sc.nextInt();

                int hasil = a / b;
                System.out.println("Hasil pembagian: " + hasil);
                break;

            } catch (ArithmeticException e) {
                System.out.println("Tidak bisa dibagi dengan nol!");

            } catch (Exception e) {
                System.out.println("Input harus berupa angka!");
                sc.nextLine();

            } finally {
                System.out.println("Proses pengecekan selesai");
            }
        }

        sc.close();
    }
}


