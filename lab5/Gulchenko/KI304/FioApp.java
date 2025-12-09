package lab5.Gulchenko.KI304;

import java.io.*;
import java.util.*;

/**
 * Class <code>FioApp</code> — драйвер для класу CalcWFio
 * Реалізує роботу з файлами у текстовому і двійковому форматі
 * 
 * @author Gulchenko
 * @version 1.0
 */
public class FioApp {

    public static void main(String[] args) throws IOException {
        CalcWFio obj = new CalcWFio();
        Scanner s = new Scanner(System.in);

        System.out.print("Enter X (in degrees): ");
        double x = s.nextDouble();

        obj.calculate(x);
        System.out.println("Result is: " + obj.getResult());

        obj.writeResTxt("result.txt");
        obj.writeResBin("result.bin");

        obj.readResBin("result.bin");
        System.out.println("Result read from binary file: " + obj.getResult());

        obj.readResTxt("result.txt");
        System.out.println("Result read from text file: " + obj.getResult());
    }
}

/**
 * Class <code>CalcWFio</code>
 * Реалізує методи запису та читання результатів у файли
 */
class CalcWFio {
    private double result;

    public void calculate(double x) {
        double rad = x * Math.PI / 180.0;
        if (Math.sin(rad) == 0)
            throw new ArithmeticException("sin(x) = 0 — division by zero!");
        result = (2.0 * x) / Math.sin(rad);
    }

    public double getResult() {
        return result;
    }

    public void writeResTxt(String fName) throws FileNotFoundException {
        PrintWriter f = new PrintWriter(fName);
        f.printf("%f ", result);
        f.close();
    }

    public void readResTxt(String fName) {
        try {
            File f = new File(fName);
            if (f.exists()) {
                Scanner s = new Scanner(f);
                result = s.nextDouble();
                s.close();
            } else {
                throw new FileNotFoundException("File " + fName + " not found");
            }
        } catch (FileNotFoundException ex) {
            System.out.println(ex.getMessage());
        }
    }

    public void writeResBin(String fName) throws IOException {
        DataOutputStream f = new DataOutputStream(new FileOutputStream(fName));
        f.writeDouble(result);
        f.close();
    }

    public void readResBin(String fName) throws IOException {
        DataInputStream f = new DataInputStream(new FileInputStream(fName));
        result = f.readDouble();
        f.close();
    }
}