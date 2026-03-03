package org.example;

public class Main {
    public static void main(String[] args) {
        System.out.println("Add int: " + MathFunctions.add(5, 3));
        System.out.println("Add double: " + MathFunctions.add(5.5, 2.2));

        System.out.println("Sub: " + MathFunctions.sub(10, 4));

        System.out.println("Multiply: " + MathFunctions.multiply(3, 4));

        System.out.println("Div double: " + MathFunctions.div(15.0, 2));

        System.out.println("Abs: " + MathFunctions.abs(-7));

        System.out.println("Pow: " + MathFunctions.pow(6));
    }
}