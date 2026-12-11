import java.util.Scanner;

public class projek {

    static Scanner input = new Scanner(System.in);
    static String[] judul = new String[20];
    static String[] platform = new String[20];
    static String[] status = new String[20];
    static int jumlah = 0;

    public static void main(String[] args) {
        int pilihan;

        do {
            System.out.println("\n=== KOLEKSI GAME PRIBADI ===");
            System.out.println("1 Tambah | 2 Lihat | 3 Ubah status | 0 Keluar");
            System.out.print("Pilihan: ");
            pilihan = bacaAngka(input);

            switch (pilihan) {
                case 1:
                    tambahGame(input);
                    break;

                case 2:
                    lihatKoleksi(jumlah);
                    break;

                case 3:
                    ubahStatus(input, jumlah);
                    break;

                case 0:
                    System.out.println("Program selesai.");
                    break;

                default:
                    System.out.println("Pilihan tidak valid.");
            }

        } while (pilihan != 0);

        input.close();
    }

    static int bacaAngka(Scanner input) {
        try {
            return Integer.parseInt(input.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    static void tambahGame(Scanner input) {
        if (jumlah == judul.length) {
            System.out.println("Koleksi penuh, maksimal 20 game.");
            return;
        }

        System.out.print("Judul game: ");
        String judulBaru = input.nextLine().trim();

        System.out.print("Platform: ");
        String platformBaru = input.nextLine().trim();

        if (judulBaru.isEmpty() || platformBaru.isEmpty()) {
            System.out.println("Judul dan platform wajib diisi.");
            return;
        }

        simpanGame(judulBaru, platformBaru);

        System.out.println("Game berhasil ditambahkan.");
    }

    static void simpanGame(String judulBaru, String platformBaru) {
        judul[jumlah] = judulBaru;
        platform[jumlah] = platformBaru;
        status[jumlah] = "Belum dimainkan";
        jumlah++;
    }

    static void lihatKoleksi(int jumlah) {
        if (jumlah == 0) {
            System.out.println("Koleksi masih kosong.");
            return;
        }

        System.out.println("\nDAFTAR KOLEKSI GAME");

        for (int i = 0; i < jumlah; i++) {
            System.out.println((i + 1) + ". " + judul[i]
                + " | " + platform[i] + " | " + status[i]);
        }

        System.out.println("Total game: " + jumlah);
    }

    static void ubahStatus(Scanner input, int jumlah) {
        if (jumlah == 0) {
            System.out.println("Koleksi masih kosong.");
            return;
        }

        for (int i = 0; i < jumlah; i++) {
            System.out.println((i + 1) + ". " + judul[i]);
        }

        System.out.print("Nomor game: ");
        int nomor = bacaAngka(input);

        if (nomor < 1 || nomor > jumlah) {
            System.out.println("Nomor game tidak valid.");
            return;
        }

        System.out.println("1 Belum | 2 Sedang | 3 Selesai dimainkan");
        System.out.print("Kode status: ");
        int kode = bacaAngka(input);

        if (gantiStatus(nomor, kode)) {
            System.out.println("Status game berhasil diubah.");
        } else {
            System.out.println("Kode status tidak valid.");
        }
    }

    static boolean gantiStatus(int nomor, int kode) {
        switch (kode) {
            case 1:
                status[nomor - 1] = "Belum dimainkan";
                return true;

            case 2:
                status[nomor - 1] = "Sedang dimainkan";
                return true;

            case 3:
                status[nomor - 1] = "Selesai dimainkan";
                return true;

            default:
                return false;
        }
    }
}