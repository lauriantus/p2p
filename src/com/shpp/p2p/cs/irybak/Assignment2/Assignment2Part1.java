package com.shpp.p2p.cs.irybak.Assignment2;

import com.shpp.cs.a.console.TextProgram;

import java.util.Objects;

/**
 * <b><i>Мета:</i></b> написати консольну програму, яка буде приймати на вхід 3 числа типу double (a,b,c),
 * і видавати корені квадратного рівняння.<br>
 * Про всяк випадок — ось воно: a*(x^2) + b*x + c = 0<br>
 * До речі, отримати квадратний корінь числа можна так:double <u>y = Math.sqrt(x)</u><br>
 * Відповідно, вид програми буде щось на кшталт:<br><br>
 * Please enter a: 1<br>
 * Please enter b: 2<br>
 * Please enter c: 1<br>
 * There is one root: -1.0<br><br>
 * Please enter a: 1<br>
 * Please enter b: -3<br>
 * Please enter c: -4<br>
 * There are two roots: 4.0 and -1.0<br><br>
 * Please enter a: 2<br>
 * Please enter b: 4<br>
 * Please enter c: 6<br>
 * There are no real roots
 */
public class Assignment2Part1 extends TextProgram {
    public void run() {
        String continue_program = "";
        do  {
            println("This program can to find root of (ax² + bx + c = 0)"); // description
            double[] coefficients = input();        // ask coefficients a, b, c
            outputEquation(coefficients);           // prints equation with coefficients
            double[] roots = roots(coefficients);   // find the roots in this equation
            outputResult(roots);                    // prints the result of mathematical operations
        } while (Objects.equals(readLine("Again?"), continue_program));
    }

    private double[] input() {
        double a, b, c;
        a = readDouble("1st coefficient: ");
        b = readDouble("2st coefficient: ");
        c = readDouble("3st coefficient: ");
        return new double[]{a, b, c};
    }

    private double[] roots(double[] coef) {
        // Coefficients
        double a = coef[0];
        double b = coef[1];
        double c = coef[2];

        // Definition of the discriminant.
        double d = b * b - 2 * a * c;

        // Mathematical operations taking the value of the discriminant into account.
        if (d > 0) {                    // if D > 0 we have 2 roots
            double root1 = (-b + Math.sqrt(d)) / (2 * a);
            double root2 = (-b - Math.sqrt(d)) / (2 * a);
            return new double[]{2, root1,root2};

        } else if (d == 0) {            // if D = 0 we have 1 root
            double root = (- b)/(2 * a);
            return new double[]{1, root};

        } else {                        // if D < 0 we haven't roots
            return new double[]{0};
        }
    }

    private void outputEquation(double [] coefficients) {
        // Coefficients
        double a = coefficients [0];
        double b = coefficients [1];
        double c = coefficients [2];

        /* Build equation for user(general view) */
        System.out.printf("%.1fx²", a);        // first coefficient with x²
        if (b >= 0) {                          // aligning the sign before the coefficient
            print(" + ");
        }
        System.out.printf("%.1fx", b);         // second coefficient with x
        if (c >= 0) {                          // aligning the sign before the coefficient
            print(" + ");
        }
        System.out.printf("%.1f = 0\n", c );   // third coefficient and "= 0"
    }

    private void outputResult(double[] roots) {
        if (roots[0] == 0) {            // if number of roots 0
            println(" There are no real roots!");
        } else if (roots[0] == 1) {     // if number of roots 1
            System.out.printf("There is one root: %.1f", roots[1]);
        } else {                        // if number of roots 2
            System.out.printf("There are two roots: %.1f and %.1f.\n",roots[1], roots[2]);
        }
    }
}
