import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class fileReading {

    public static void main(String[] args) {
        // Variabel untuk menampung data nilai tertinggi
        String namaTertinggi = "";
        int nilaiMaksimal = -1; // Inisialisasi dengan nilai rendah

        try(BufferedReader reader = new BufferedReader(new FileReader("nilai.txt"))) {

            String baris;
            while ((baris = reader.readLine()) != null) {
                String[] data = baris.split(",");
                String nama = data[0];
                int nilai = Integer.parseInt(data[1].trim()); // trim() untuk menghapus spasi tak sengaja

                // Logika pengecekan nilai tertinggi
                if (nilai > nilaiMaksimal) {
                    nilaiMaksimal = nilai;
                    namaTertinggi = nama;
                }

                System.out.println("Nama: " + nama + " | Nilai: " + nilai);
            }

            // Menampilkan hasil setelah semua baris dibaca
            System.out.println("\n------------------------------");
            if (nilaiMaksimal != -1) {
                System.out.println("Mahasiswa dengan nilai tertinggi:");
                System.out.println("Nama  : " + namaTertinggi);
                System.out.println("Nilai : " + nilaiMaksimal);
            } else {
                System.out.println("File kosong atau tidak ada data.");
            }

        } catch(IOException e) {
            System.out.println("Error: " + e.getMessage());
        } catch(NumberFormatException e) {
            System.out.println("Error: Format angka pada file salah.");
        }
    }
}
