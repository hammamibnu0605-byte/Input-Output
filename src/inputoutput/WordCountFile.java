// File: WordCountFile.java
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

public class WordCountFile {
    public static void main(String[] args) {
        Path inputPath = Paths.get("input.txt");
        Path outputPath = Paths.get("count.txt");

        Map<String, Integer> freq = new HashMap<>();

        // Baca file input
        try (BufferedReader br = Files.newBufferedReader(inputPath, StandardCharsets.UTF_8)) {
            String line;
            while ((line = br.readLine()) != null) {
                // Normalisasi: huruf kecil + hapus tanda baca
                line = line.toLowerCase().replaceAll("[^a-z0-9\\s]", "");
                String[] words = line.trim().split("\\s+");
                for (String word : words) {
                    if (!word.isEmpty()) {
                        freq.put(word, freq.getOrDefault(word, 0) + 1);
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Gagal membaca file: " + e.getMessage());
            return;
        }

        // Tulis hasil ke count.txt
        try (BufferedWriter bw = Files.newBufferedWriter(outputPath, StandardCharsets.UTF_8)) {
            for (Map.Entry<String, Integer> entry : freq.entrySet()) {
                bw.write(entry.getKey() + ": " + entry.getValue());
                bw.newLine();
            }
            System.out.println("Hasil tersimpan di count.txt");
        } catch (IOException e) {
            System.err.println("Gagal menulis file: " + e.getMessage());
        }
    }
}
