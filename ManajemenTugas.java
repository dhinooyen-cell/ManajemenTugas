import java.util.ArrayList;
import java.util.Scanner;

// Kelas Tugas
class Tugas {
    private String mataKuliah;
    private String deadline;
    private boolean selesai;

    public Tugas(String mataKuliah, String deadline) {
        this.mataKuliah = mataKuliah;
        this.deadline = deadline;
        this.selesai = false;
    }

    public void tandaiSelesai() {
        this.selesai = true;
    }

    public boolean isSelesai() {
        return selesai;
    }

    public String getMataKuliah() {
        return mataKuliah;
    }

    public String getDeadline() {
        return deadline;
    }

    @Override
    public String toString() {
        return mataKuliah + " (Deadline: " + deadline + ") - " + 
               (selesai ? "✅ Selesai" : "❌ Belum Selesai");
    }
}

// Kelas Mahasiswa
class Mahasiswa {
    private String nama;
    private ArrayList<Tugas> daftarTugas;

    public Mahasiswa(String nama) {
        this.nama = nama;
        this.daftarTugas = new ArrayList<>();
    }

    public void tambahTugas(Tugas tugas) {
        daftarTugas.add(tugas);
    }

    public void tampilkanTugas() {
        if (daftarTugas.isEmpty()) {
            System.out.println("Belum ada tugas yang dicatat.");
        } else {
            System.out.println("📋 Daftar Tugas:");
            for (int i = 0; i < daftarTugas.size(); i++) {
                System.out.println((i + 1) + ". " + daftarTugas.get(i));
            }
        }
    }

    public void tandaiSelesai(int index) {
        if (index >= 0 && index < daftarTugas.size()) {
            daftarTugas.get(index).tandaiSelesai();
            System.out.println("Tugas berhasil ditandai selesai!");
        } else {
            System.out.println("Nomor tugas tidak valid.");
        }
    }
}

// Kelas Main / ManajemenTugas
public class ManajemenTugas {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan nama mahasiswa: ");
        String nama = input.nextLine();
        Mahasiswa mhs = new Mahasiswa(nama);

        int pilihan;
        do {
            System.out.println("\n===== MENU MANAJEMEN TUGAS =====");
            System.out.println("1. Tambah Tugas");
            System.out.println("2. Lihat Daftar Tugas");
            System.out.println("3. Tandai Tugas Selesai");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();
            input.nextLine(); // buang newline

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan nama mata kuliah: ");
                    String matkul = input.nextLine();
                    System.out.print("Masukkan deadline (misal: 24 Agustus 2025): ");
                    String deadline = input.nextLine();
                    mhs.tambahTugas(new Tugas(matkul, deadline));
                    System.out.println("Tugas berhasil ditambahkan!");
                    break;

                case 2:
                    mhs.tampilkanTugas();
                    break;

                case 3:
                    mhs.tampilkanTugas();
                    System.out.print("Masukkan nomor tugas yang selesai: ");
                    int no = input.nextInt();
                    mhs.tandaiSelesai(no - 1);
                    break;

                case 0:
                    System.out.println("Terima kasih sudah menggunakan sistem manajemen tugas!");
                    break;

                default:
                    System.out.println("Pilihan tidak valid.");
            }

        } while (pilihan != 0);
        input.close();
    }
}
