// File: CopyFileBinary.java
import java.io.*;

public class CopyFileBinary {
    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("Usage: java CopyFileBinary <sumber> <tujuan>");
            return;
        }

        String source = args[0];
        String dest = args[1];

        try (FileInputStream fis = new FileInputStream(source);
             FileOutputStream fos = new FileOutputStream(dest)) {

            byte[] buffer = new byte[8192];
            int bytesRead;

            while ((bytesRead = fis.read(buffer)) != -1) {
                fos.write(buffer, 0, bytesRead);
            }

            System.out.println("File berhasil disalin ke " + dest);

        } catch (IOException e) {
            System.err.println("Terjadi kesalahan: " + e.getMessage());
        }
    }
}
