package pertemuan11;


public class soal2 {
    public static void main(String[] args) {

        // 1. ArithmeticException
        try {
            int a = 15 / 0;
            System.out.println(a);
        } catch (ArithmeticException e) {
            System.out.println("1. " + e);
        }

        // 2. NullPointerException
        
try {
    String nama = null;
    nama = args.length > 0 ? args[0] : null;
    System.out.println(nama.length());

} catch (NullPointerException e) {
    System.out.println("2. " + e);
}


        // 3. NumberFormatException
        try {
            int angka = Integer.parseInt("sepuluh");
            System.out.println(angka);
        } catch (NumberFormatException e) {
            System.out.println("3. " + e);
        }

        // 4. ArrayIndexOutOfBoundsException
        try {
            int[] data = {1, 2};
            System.out.println(data[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("4. " + e);
        }
    }
}

