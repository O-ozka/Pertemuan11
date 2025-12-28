import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Scanner;

import javax.swing.event.InternalFrameAdapter;

enum Status {
    TERSEDIA("Buku masih bisa dipinjam"),
    DIPINJAM("Buku sedang dipinjam");

    private String deskripsi;

    Status(String deskripsi) {
        this.deskripsi = deskripsi;
    }

    public String getDeskripsi(){
        return deskripsi;
    }
}
class Buku {
    private String judul;
    private String pengarang;
    private Integer tahun;
    private Status status;
    
    public Buku(String judul, String pengarang, Integer tahun, Status status) {
        this.judul = judul;
        this.pengarang = pengarang;
        this.tahun = tahun;
        this.status = status;
    }
    //Getter 
    public String getJudul() {
        return judul;
    }
    public String getPengarang() {
        return pengarang;
    }
    public Integer getTahun() {
        return tahun;
    }
    public Status getStatus() {
        return status;
    }
    // Convert ke format txt
    public String toTXT() {
        return judul + "," + pengarang + "," + tahun + "," + status.name();
    }

    //Parse dari format TXT
    public static Buku fromTXT(String txtLine) {
        String[] data = txtLine.split("\\t");
        return new Buku(
            data[0],
            data[1],
            Integer.parseInt(data[2]),
            Status.valueOf(data[3])
        );

    }

    public String toString() {
        return "Judul: " + judul + "\n" +
            "Pengarang: " + pengarang + "\n" + 
            "Tahun: " + tahun + "\n" +
            "Status: " + status + "(" + status.getDeskripsi() + ")";
    }
    
}

class BukuFileManager {
    private String namaFile;

    public BukuFileManager(String namaFile) {
        this.namaFile = namaFile;
    }

    // Simpan data ke file 
    public void simpanBuku(ArrayList<Buku>daftarBuku) {
        try(BufferedWriter write = new BufferedWriter(new FileWriter(namaFile))) {
            for(Buku bk : daftarBuku) {
                write.write(bk.toTXT());
                write.newLine();
            }
            System.out.println("Data berhasil disimpan ke " + namaFile);
        } catch(IOException e) {
            System.out.println("Gagal menyimpan file: " + e.getMessage());
        }
    }

    // Baca data dari file
    public ArrayList<Buku>bacaBuku() {
        ArrayList<Buku>daftarBuku = new ArrayList<>();

        try(BufferedReader reader = new BufferedReader(new FileReader(namaFile))) {

            String baris;
            while ((baris = reader.readLine()) !=null) {
                Buku bk = Buku.fromTXT(baris);
                daftarBuku.add(bk);
            }
            System.out.println("Berhasil memual " + daftarBuku.size() + "data Buku");
        } catch(FileNotFoundException e) {
            System.out.println("! File belum ada, akan dibuat saat menyimpan");
        } catch(IOException e) {
            System.out.println("Error membaca file: " + e.getMessage());
        }

        return daftarBuku;
    }
}

public class sistemPerpustakaan {
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        BukuFileManager fileManager = new BukuFileManager("data_buku.txt");

        // Baca data yang sudah ada 
        ArrayList<Buku>daftarBuku = fileManager.bacaBuku();

        while(true) {
            System.out.println("\n=== Sistem Manajemen Perpustakaan ===");
            System.out.println("1. Tambah Buku");
            System.out.println("2. Tampilkan Semua Buku");
            System.out.println("3. Cari Buku");
            System.out.println("4. Simpan dan Keluar");
            System.out.print("Pilih Menu: ");

            int pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    tambahBuku(input, daftarBuku);
                    break;
                case 2:
                    tampilkanBuku(daftarBuku);
                    break;
                case 3:
                    cariBuku(input, daftarBuku);
                    break;
                case 4:
                    fileManager.simpanBuku(daftarBuku);
                    System.out.println("Program selesai");
                    return;
                default:
                    break;
            }
        }
    }

    private static void tambahBuku(Scanner input, ArrayList<Buku>daftar) {
        System.out.println("\n=== Tambah Buku ===");

        System.out.print("Judul: ");
        String judul = input.nextLine();

        System.out.print("Pengarang: ");
        String pengarang = input.nextLine();

        System.out.print("Tahun: ");
        Integer tahun = input.nextInt();
        input.nextLine();

        System.out.print("Status (TERSEDIA/DIPINJAM): ");
        String statusStr = input.nextLine().toUpperCase();
        Status status = Status.valueOf(statusStr);
        
        Buku bk = new Buku(judul, pengarang, tahun, status);
        daftar.add(bk);

        System.out.print("Buku berhasil ditambahkan!");
    }

    private static void tampilkanBuku(ArrayList<Buku>daftar) {
        System.out.println("\n === Daftar Buku ===");

        if(daftar.isEmpty()) {
            System.out.println("Belum ada data buku");
            return;
        }

        for(int i=0; i < daftar.size(); i++) {
            System.out.println("\nBuku #"+(i+1));
            System.out.println(daftar.get(i));
            System.out.println("---");
        }
    }

    private static void cariBuku(Scanner input, ArrayList<Buku>daftar) {
        System.out.print("\nMasukan judul buku yang dicari: ");
        String judulCari = input.nextLine();

        for(Buku bk : daftar) {
            if(bk.getJudul().equals(judulCari)) {
                System.out.println("\n Buku ditemukan");
                System.out.println(bk);
                return;
            }
        }

        System.out.println(("Buku tidak ditemukan!"));
    }
}