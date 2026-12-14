package com.shpp.p2p.cs.irybak.Assignment2;

import com.shpp.cs.a.console.TextProgram;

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
            println("This program can to find root of (ax² + bx + c = 0)");
            double[] coefficients = input();
            outputEquation(coefficients);
            double[] roots = roots(coefficients);
    }

    private double[] input() {
        double a, b, c;
        a = readDouble("1st coefficient: ");
        b = readDouble("2st coefficient: ");
        c = readDouble("3st coefficient: ");
        return new double[]{a, b, c};
    }

    private double[] roots(double[] coef) {
        double a = coef[0];
        double b = coef[1];
        double c = coef[2];

        double d = b * b - 2 * a * c;

        if (d > 0) {
            double root1 = (-b + Math.sqrt(d)) / (2 * a);
            double root2 = (-b - Math.sqrt(d)) / (2 * a);
            return new double[]{2, root1,root2};

        } else if (d == 0) {
            double root = (- b)/(2 * a);
            return new double[]{1, root};

        } else {
            return new double[]{0};
        }
    }

    private void outputEquation(double [] coefficients) {
        double a = coefficients [0];
        double b = coefficients [1];
        double c = coefficients [2];

        System.out.printf("%.2fx²", a);
        if (b >= 0) {
            print(" + ");
        }
        System.out.printf("%.2fx", b);
        if (c >= 0) {
            print(" + ");
        }
        System.out.printf("%.2f = 0\n", c );
    }
}
