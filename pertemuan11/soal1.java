package pertemuan11;


public class soal1 {
    public static void main(String[] args) {
        try {
            System.out.println("A");

            int[] angka = {1, 2, 3};
            System.out.println(angka[3]);

            System.out.println("B");

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("C");

        } finally {
            System.out.println("D");
        }

        System.out.println("E");
    }
}

