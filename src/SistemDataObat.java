import java.util.ArrayList;
import java.util.Scanner;

class Obat {
    private String id;
    private String nama;
    private String pabrik;
    private double harga;
    private int stok;

    public Obat(String id, String nama, String pabrik, double harga, int stok) {
        this.setId(id);
        this.setNama(nama);
        this.setPabrik(pabrik);
        this.setHarga(harga);
        this.setStok(stok);
    }

    public void tampilkan() {
        System.out.println("ID: " + getId() + " | Nama: " + getNama() +
                " | Pabrik: " + getPabrik() +
                " | Harga: " + getHarga() +
                " | Stok: " + getStok());
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getPabrik() {
        return pabrik;
    }

    public void setPabrik(String pabrik) {
        this.pabrik = pabrik;
    }

    public double getHarga() {
        return harga;
    }

    public void setHarga(double harga) {
        this.harga = harga;
    }

    public int getStok() {
        return stok;
    }

    public void setStok(int stok) {
        this.stok = stok;
    }
}

public class SistemDataObat {
    static Scanner scanner = new Scanner(System.in);
    static ArrayList<Obat> daftarObat = new ArrayList<>();

    public static void main(String[] args) {
        int pilihan;

        do {
            System.out.println("\n=== SISTEM DATA OBAT APOTEK ===");
            System.out.println("1. Tambah Obat");
            System.out.println("2. Lihat Semua Obat");
            System.out.println("3. Ubah Data Obat");
            System.out.println("4. Hapus Obat");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = scanner.nextInt();
            scanner.nextLine(); // clear buffer

            switch (pilihan) {
                case 1 -> tambahObat();
                case 2 -> lihatDaftarObat();
                case 3 -> ubahObat();
                case 4 -> hapusObat();
                case 0 -> System.out.println("Terima kasih!");
                default -> System.out.println("Pilihan tidak valid!");
            }
        } while (pilihan != 0);
    }

    private static void ubahObat() {
    }

    static void tambahObat() {
        System.out.print("Masukkan ID: ");
        String id = scanner.nextLine();
        System.out.print("Masukkan Nama Obat: ");
        String nama = scanner.nextLine();
        System.out.print("Masukkan Pabrik: ");
        String pabrik = scanner.nextLine();
        System.out.print("Masukkan Harga: ");
        double harga = scanner.nextDouble();
        System.out.print("Masukkan Stok: ");
        int stok = scanner.nextInt();
        scanner.nextLine(); // clear buffer

        daftarObat.add(new Obat(id, nama, pabrik, harga, stok));
        System.out.println("Obat berhasil ditambahkan!");
    }

    static void lihatDaftarObat() {
        if (daftarObat.isEmpty()) {
            System.out.println("Belum ada data obat.");
        } else {
            System.out.println("\n-- Daftar Obat --");
            for (Obat o : daftarObat) {
                o.tampilkan();
            }
        }
    }

    static void editDataobat() {
        System.out.print("Masukkan ID Obat yang ingin diubah: ");
        String id = scanner.nextLine();
        boolean ditemukan = false;

        for (Obat o : daftarObat) {
            if (o.getId().equalsIgnoreCase(id)) {
                System.out.print("Nama baru: ");
                o.setNama(scanner.nextLine());
                System.out.print("Pabrik baru: ");
                o.setPabrik(scanner.nextLine());
                System.out.print("Harga baru: ");
                o.setHarga(scanner.nextDouble());
                System.out.print("Stok baru: ");
                o.setStok(scanner.nextInt());
                scanner.nextLine();
                System.out.println("Data berhasil diubah!");
                ditemukan = true;
                break;
            }
        }

        if (!ditemukan) {
            System.out.println("Obat dengan ID tersebut tidak ditemukan.");
        }
    }

    static void hapusObat() {
        System.out.print("Masukkan ID Obat yang ingin dihapus: ");
        String id = scanner.nextLine();
        boolean dihapus = daftarObat.removeIf(o -> o.getId().equalsIgnoreCase(id));

        if (dihapus) {
            System.out.println("Data berhasil dihapus!");
        } else {
            System.out.println("Obat dengan ID tersebut tidak ditemukan.");
        }
    }
}
