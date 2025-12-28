import java.util.ArrayList;

public class Wrapper {
    public static void main(String[] args) {

        ArrayList<String> daftarAngkaString = new ArrayList<>();

        // Menambahkan data
        daftarAngkaString.add("90");
        daftarAngkaString.add("27");
        daftarAngkaString.add("87");

        ArrayList<Integer> daftarAngka = new ArrayList<>();

        for (String i : daftarAngkaString) {
            daftarAngka.add(Integer.valueOf(i));
        }

        System.out.println("Hasil Integer : " + daftarAngka);
    }
}
