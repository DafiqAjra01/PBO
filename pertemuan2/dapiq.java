package pertemuan2;
import java.util.Scanner;

public class dapiq{
    public static void main(String[] args) {
        double luas, alas, tinggi;
        Scanner input = new Scanner(System.in);

        System.out.println("MASUKKAN ALAS : ");
        alas = input.nextDouble();

        System.out.println("MASUKKAN TINGGI : ");
        tinggi = input.nextDouble();

        luas = 0.5 * alas * tinggi;

        System.out.println("HASIL : " + luas);
        input.close();
    }

}

    

