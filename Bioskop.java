import java.util.ArrayList;
import java.util.Scanner;

public class Bioskop {

    static final int ROWS = 7;
    static final int COLS = 10;
    static char[][] kursi = new char[ROWS][COLS]; // 'O' kosong, 'X' terisi
    static ArrayList<String> pesanan = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        inisialisasiKursi();

        while (true) {
            System.out.println("\n=== BIOSKOP FAR===");
            System.out.println("1. Pemesanan");
            System.out.println("2. Tiket Saya");
            System.out.println("3. Cek Ketersediaan Seat");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            String pilihan = scanner.nextLine().trim();

            switch (pilihan) {
                case "1":
                    menuPemesanan();
                    break;
                case "2":
                    menuTiketSaya();
                    break;
                case "3":
                    menuCekKursi();
                    break;
                case "0":
                    System.out.println("Keluar...");
                    return;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        }
    }

    // Inisialisasi kursi jadi O semua
    static void inisialisasiKursi() {
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                kursi[r][c] = 'O';
            }
        }
    }

    // MENU PEMESANAN
    static void menuPemesanan() {
        while (true) {
            System.out.println("\n=== PEMESANAN ===");
            tampilkanLayout();
            System.out.println("1. Pesan Kursi");
            System.out.println("0. Kembali");
            System.out.print("Pilih: ");
            String pilih = scanner.nextLine().trim();

            switch (pilih) {
                case "1":
                    prosesPesanMulti();
                    break;
                case "0":
                    return;
                default:
                    System.out.println("Pilihan tidak dikenal.");
            }
        }
    }

    // MENU TIKET SAYA
    static void menuTiketSaya() {
        System.out.println("\n=== TIKET SAYA ===");

        if (pesanan.isEmpty()) {
            System.out.println("Belum ada tiket yang dipesan.");
            System.out.println("Tekan enter untuk kembali.");
            scanner.nextLine();
            return;
        }

        ArrayList<String> sorted = new ArrayList<>(pesanan);
        quickSort(sorted, 0, sorted.size() - 1);

        System.out.println("Kursi yang dipesan:");
        for (String s : sorted) System.out.print(s + " ");
        System.out.println();

        int total = hitungPesananRekursif(sorted, 0);
        System.out.println("Total tiket: " + total);

        System.out.println("\nTekan enter untuk kembali.");
        scanner.nextLine();
    }

    //Cek Ketersediaan kursi
    static void menuCekKursi() {
        System.out.println("\n=== CEK KETERSEDIAAN SEAT ===");

        System.out.print("Masukkan kode kursi (contoh: C6): ");
        String kode = scanner.nextLine().trim().toUpperCase();

        if (!validKode(kode)) {
            System.out.println("Kode kursi tidak valid.");
            System.out.println("Tekan enter untuk kembali.");
            scanner.nextLine();
            return;
        }

        // Penerapan SEARCHING (linear search)
        boolean ditemukan = false;
        for (String s : pesanan) {
            if (s.equals(kode)) {
                ditemukan = true;
                break;
            }
        }

        if (ditemukan) {
            System.out.println("Kursi " + kode + " TIDAK tersedia (sudah dipesan).");
            System.out.println("\nTekan enter untuk kembali.");
            scanner.nextLine();
            return;
        }

        // tersedia
        System.out.println("Kursi " + kode + " MASIH tersedia.");
        System.out.print("Pesan kursi ini? (y/n): ");
        String jawab = scanner.nextLine().trim();

        if (jawab.equalsIgnoreCase("y")) {
            int r = kode.charAt(0) - 'A';
            int c = Integer.parseInt(kode.substring(1)) - 1;

            kursi[r][c] = 'X';
            if (!pesanan.contains(kode)) pesanan.add(kode);
            System.out.println("Kursi " + kode + " berhasil dipesan!");
            System.out.println("\nTekan enter untuk kembali.");
            scanner.nextLine();
        } else {
            System.out.println("Kursi tidak dipesan.");
            System.out.println("Tekan enter untuk kembali.");
            scanner.nextLine();
        }

    }

    // TAMPILAN LAYOUT KURSI
    static void tampilkanLayout() {
        System.out.println();

        System.out.print("   ");
        for (int n = 1; n <= COLS; n++) {
            System.out.printf("%3d", n);
        }
        System.out.println();

        for (int r = 0; r < ROWS; r++) {
            char row = (char) ('A' + r);
            System.out.printf(" %c ", row);

            for (int c = 0; c < COLS; c++) {
                System.out.printf("%3c", kursi[r][c]);
            }
            System.out.println();
        }

        int width = 4 + (COLS * 3);
        String layar = "* LAYAR *";
        int pad = (width - layar.length()) / 2;

        System.out.println();
        System.out.println(" ".repeat(pad) + layar);
        System.out.println();
    }

    // PEMESANAN MULTI
    static void prosesPesanMulti() {
        System.out.println("Masukkan kursi (misal: C3,C4 atau A1 B2 D7)");
        System.out.print("Input: ");
        String raw = scanner.nextLine().trim().toUpperCase();

        if (raw.isEmpty()) {
            System.out.println("Tidak ada input.");
            System.out.println("\nTekan enter untuk kembali.");
            scanner.nextLine();
            return;
        }

        raw = raw.replace(",", " ");
        String[] parts = raw.split("\\s+");

        for (String kode : parts) {
            if (!validKode(kode)) {
                System.out.println("Format salah: " + kode);
                continue;
            }
            int r = kode.charAt(0) - 'A';
            int c = Integer.parseInt(kode.substring(1)) - 1;

            if (kursi[r][c] == 'X') {
                System.out.println("Kursi " + kode + " sudah terisi.");
            } else {
                kursi[r][c] = 'X';
                if (!pesanan.contains(kode)) pesanan.add(kode);
                System.out.println("Kursi " + kode + " berhasil dipesan.");
            }
        }
        System.out.println("\nTekan enter untuk kembali.");
        scanner.nextLine();
    }

    // QUICKSORT UNTUK PESANAN
    static void quickSort(ArrayList<String> arr, int low, int high) {
        if (low < high) {
            int p = partition(arr, low, high);
            quickSort(arr, low, p - 1);
            quickSort(arr, p + 1, high);
        }
    }

    static int partition(ArrayList<String> arr, int low, int high) {
        String pivot = arr.get(high);
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (compareSeat(arr.get(j), pivot) < 0) {
                i++;
                swap(arr, i, j);
            }
        }
        swap(arr, i + 1, high);
        return i + 1;
    }

    static void swap(ArrayList<String> arr, int a, int b) {
        String tmp = arr.get(a);
        arr.set(a, arr.get(b));
        arr.set(b, tmp);
    }

    // Perbandingan A1 < A2 < B1 < C10
    static int compareSeat(String s1, String s2) {
        char r1 = s1.charAt(0);
        char r2 = s2.charAt(0);
        if (r1 != r2) return r1 - r2;

        int n1 = Integer.parseInt(s1.substring(1));
        int n2 = Integer.parseInt(s2.substring(1));
        return n1 - n2;
    }

    // REKURSI HITUNG PESANAN
    static int hitungPesananRekursif(ArrayList<String> list, int idx) {
        if (idx >= list.size()) return 0;
        return 1 + hitungPesananRekursif(list, idx + 1);
    }

    // VALIDASI KODE
    static boolean validKode(String kode) {
        if (kode.length() < 2 || kode.length() > 3) return false;
        char row = kode.charAt(0);
        if (row < 'A' || row > 'G') return false;

        try {
            int num = Integer.parseInt(kode.substring(1));
            return num >= 1 && num <= 10;
        } catch (Exception e) {
            return false;
        }
    }
}