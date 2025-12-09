/****************************************************************************
 * Copyright (c) 2025 Lviv Polytechnic National University.
 ****************************************************************************/
package lab4.Gulchenko.KI304;

import java.io.*;
import java.util.Scanner;

import static java.lang.System.out;

/**
 * Class <code>EquationsApp</code> Implements driver for Equations class
 * 
 * @author Gulchenko
 * @version 1.0
 */
public class EquationsApp {

    /**
     * Main method of the program
     * 
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        try {
            out.print("Enter file name: ");
            Scanner in = new Scanner(System.in);
            String fName = in.nextLine();
            PrintWriter fout = new PrintWriter(new File(fName));

            try {
                try {
                    Equations eq = new Equations();
                    out.print("Enter X (in degrees): ");
                    double x = in.nextDouble();
                    double result = eq.calculate(x);
                    fout.println("Result: " + result);
                    out.println("Result written to file.");
                } finally {
                    fout.flush();
                    fout.close();
                }
            } catch (CalcException ex) {
                out.println(ex.getMessage());
            }
        } catch (FileNotFoundException ex) {
            out.println("Exception reason: Perhaps wrong file path.");
        }
    }
}

class CalcException extends ArithmeticException {
    public CalcException() {
    }

    public CalcException(String cause) {
        super(cause);
    }
}

class Equations {
    public double calculate(double x) throws CalcException {
        double y;
        double rad = x * Math.PI / 180.0;

        try {
            y = (2.0 * x) / Math.sin(rad);

            if (Double.isNaN(y) || Double.isInfinite(y) || Math.sin(rad) == 0) {
                throw new ArithmeticException();
            }
        } catch (ArithmeticException ex) {
            if (Math.sin(rad) == 0)
                throw new CalcException("Exception reason: sin(x) = 0 (division by zero)");
            else if (x == 0)
                throw new CalcException("Exception reason: X = 0");
            else
                throw new CalcException("Unknown reason of the exception during calculation");
        }

        return y;
    }
}