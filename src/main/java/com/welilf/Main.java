package com.welilf;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        int a = 10;
        int b = 20;
        double c = 5.5;
        double d = 2.0;

        System.out.println("0: арифметические операции над int");
        System.out.println("a + b = " + (a + b));
        System.out.println("b - a = " + (b - a));
        System.out.println("a * b = " + (a * b));
        System.out.println("b / a = " + (b / a));

        System.out.println("\n1: арифметические операции с int и double");
        double firstResult = a + b * c / d - 3;
        System.out.println("a + b * c / d - 3 = " + firstResult);

        System.out.println("\n2: логические операции");
        System.out.println("a < b: " + (a < b));
        System.out.println("a > b: " + (a > b));
        System.out.println("a >= b: " + (a >= b));
        System.out.println("a <= b: " + (a <= b));

        System.out.println("\n3: Диапазоны типов float и double");
        System.out.println("Float max: " + Float.MAX_VALUE);
        System.out.println("Float min (положительное): " + Float.MIN_VALUE);
        System.out.println("Double max: " + Double.MAX_VALUE);
        System.out.println("Double min (положительное): " + Double.MIN_VALUE);

        System.out.println("\n4: переполнение int");
        int maxInt = Integer.MAX_VALUE;
        int overflow = maxInt + 1;
        System.out.println("Integer.MAX_VALUE = " + maxInt);
        System.out.println("overflow = " + overflow);
    }
}