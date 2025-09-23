import java.io.*;
import java.util.*;

/**
 * Квадратична матриця n x n
 * у вигляді п1іскового годинника
 */
public class Lab1GulchenkoKI304 {

    public static void main(String[] args) throws FileNotFoundException {
        int n;
        String filler;

        Scanner in = new Scanner(System.in);
        File dataFile = new File("MyFile.txt");
        PrintWriter fout = new PrintWriter(dataFile);

        System.out.print("Введіть розмір квадратної матриці: ");
        n = in.nextInt();
        in.nextLine();

        System.out.print("\nВведіть символ-заповнювач: ");
        filler = in.nextLine();

        if (filler.length() != 1) {
            System.out.println("Помилка: потрібно ввести лише один символ!");
            return;
        }
        char ch = filler.charAt(0);

        char[][] arr = new char[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i <= j && i <= n - j - 1) {

                    arr[i][j] = ch;
                } else if (i >= j && i >= n - j - 1) {

                    arr[i][j] = ch;
                } else {
                    arr[i][j] = ' ';
                }
            }

        }

        System.out.println("\nСформована матриця:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(arr[i][j] + " ");
                fout.print(arr[i][j] + " ");
            }
            System.out.println();
            fout.println();
        }

        fout.flush();
        fout.close();
        System.out.println("\nРезультат записано у файл MyFile.txt");
    }
}
