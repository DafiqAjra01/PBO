package Pertemuan10;

import java.util.Scanner;

// Superclass
class Game {
    private String judul;
    private String status;

    // setter
    public void setJudul(String judul) {
        this.judul = judul;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // getter
    public String getJudul() {
        return judul;
    }

    public String getStatus() {
        return status;
    }

    public String getJenisGame() {
        return "Game umum";
    }

    // Polymorphism
    public String caraBermain() {
        return "Menggunakan perangkat yang tersedia";
    }
}

// Hierarchical Inheritance
class ConsoleGame extends Game {
    @Override
    public String getJenisGame() {
        return "Console";
    }

    // Polymorphism
    @Override
    public String caraBermain() {
        return "Menggunakan controller";
    }
}

class PCGame extends Game {
    @Override
    public String getJenisGame() {
        return "PC";
    }

    // Polymorphism
    @Override
    public String caraBermain() {
        return "Menggunakan keyboard dan mouse";
    }
}

class MobileGame extends Game {
    @Override
    public String getJenisGame() {
        return "Mobile";
    }

    // Polymorphism
    @Override
    public String caraBermain() {
        return "Menggunakan layar sentuh";
    }
}

// Main class
public class projekuy {

    // Typical Calling Sequence
    public static void tambahGame(Game game, Scanner input) {
        System.out.println("tambah game");
        inputDataGame(game, input);
    }

    // Reference Variables
    public static void inputDataGame(Game game, Scanner input) {
        System.out.print("judul game: ");
        game.setJudul(input.nextLine());

        System.out.print("status: ");
        game.setStatus(input.nextLine());
    }

    // Simple Variables
    public static int hitungSisa(int jumlah) {
        int sisa = 10 - jumlah;
        return sisa;
    }

    // Reference Variables
    public static void lihatGame(Game[] daftarGame, int jumlah) {
        if (jumlah == 0) {
            System.out.println("belum ada game");
        } else {
            for (int i = 0; i < jumlah; i++) {
                System.out.println("game ke-" + (i + 1));
                System.out.println("jenis: " + daftarGame[i].getJenisGame());
                System.out.println("judul: " + daftarGame[i].getJudul());
                System.out.println("status: " + daftarGame[i].getStatus());

                // Implementasi Polymorphism
                System.out.println("cara bermain: " + daftarGame[i].caraBermain());
            }
        }
    }

    // Reference Variables
    public static void ubahStatus(Game game, String statusBaru) {
        game.setStatus(statusBaru);
    }

    // Memilih subclass Game
    public static Game buatGame(Scanner input) {
        System.out.println("jenis game: 1. console  2. PC  3. mobile");
        System.out.print("pilihan jenis: ");
        int jenis = input.nextInt();
        input.nextLine();

        switch (jenis) {
            case 1:
                return new ConsoleGame();
            case 2:
                return new PCGame();
            case 3:
                return new MobileGame();
            default:
                System.out.println("jenis tidak valid, menggunakan game umum");
                return new Game();
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Array maksimal 10 game
        Game[] daftarGame = new Game[10];

        int jumlahGame = 0;
        int pilihan = 0;

        do {
            System.out.println("\n1. tambah game");
            System.out.println("2. lihat game");
            System.out.println("3. ubah status");
            System.out.println("0. keluar");
            System.out.print("pilihan: ");

            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    if (jumlahGame < 10) {
                        Game game = buatGame(input);

                        tambahGame(game, input);

                        daftarGame[jumlahGame] = game;
                        jumlahGame++;

                        System.out.println("game berhasil ditambah");

                        int sisa = hitungSisa(jumlahGame);
                        System.out.println("sisa slot: " + sisa);
                    } else {
                        System.out.println("data sudah penuh");
                    }
                    break;

                case 2:
                    lihatGame(daftarGame, jumlahGame);
                    break;

                case 3:
                    System.out.print("nomor game: ");
                    int nomor = input.nextInt();
                    input.nextLine();

                    if (nomor > 0 && nomor <= jumlahGame) {
                        System.out.print("status baru: ");
                        String statusBaru = input.nextLine();

                        ubahStatus(daftarGame[nomor - 1], statusBaru);

                        System.out.println("status berhasil diubah");
                    } else {
                        System.out.println("game tidak ditemukan");
                    }
                    break;

                case 0:
                    System.out.println("program selesai");
                    break;

                default:
                    System.out.println("pilihan tidak valid");
            }

        } while (pilihan != 0);

        input.close();
    }
}