import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class fileWriting {
    public static void main(String[] args) {
        try(BufferedWriter write = new BufferedWriter(new FileWriter("log.txt",true))) {
            write.write("Log baru: " + new java.util.Date());
            write.newLine();;

            System.out.println("Log berhasil ditambahkan");
        } catch(IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
