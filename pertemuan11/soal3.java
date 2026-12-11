package pertemuan11;


import java.util.Scanner;

public class soal3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan umur: ");
                int umur = sc.nextInt();

                System.out.println("Umur: " + umur);
                break;

            } catch (Exception e) {
                System.out.println("Harus berupa angka!");
                sc.nextLine();
            }
        }

        sc.close();
    }
}
