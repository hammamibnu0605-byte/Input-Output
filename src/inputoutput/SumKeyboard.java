// File: SumKeyboard.java
import java.util.Scanner;

public class SumKeyboard {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan angka pertama: ");
        int a = sc.nextInt();
        System.out.print("Masukkan angka kedua: ");
        int b = sc.nextInt();
        System.out.println("Jumlah: " + (a + b));
        sc.close(); // menutup scanner
    }
}
