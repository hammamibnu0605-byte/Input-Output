// File: HitungKata.java
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class HitungKata {
    public static void main(String[] args) {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
            System.out.print("Masukkan teks: ");
            String line = br.readLine();
            if (line == null || line.isEmpty()) {
                System.out.println("Tidak ada kata.");
                return;
            }
            String[] words = line.trim().split("\\s+");
            System.out.println("Jumlah kata: " + words.length);
        } catch (IOException e) {
            System.err.println("Terjadi kesalahan input: " + e.getMessage());
        }
    }
}
