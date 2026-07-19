package com.mycompany.tarea3java;

/**
 * @author Daniela Mariana Sanchez Alava
 */
public class Ejercicio5 {

    public static void operaciones(double a, double b) {

        System.out.println("Suma: " + (a + b));
        System.out.println("Resta: " + (a - b));
        System.out.println("Multiplicación: " + (a * b));

        if (b != 0) {
            System.out.println("División: " + (a / b));
        } else {
            System.out.println("No se puede dividir para cero.");
        }
    }

    public static void main(String[] args) {

        operaciones(10, 5);

    }
}
