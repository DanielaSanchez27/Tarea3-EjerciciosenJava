package com.mycompany.tarea3java;

/**
 * @author Daniela Mariana Sanchez Alava
 */
public class Ejercicio11 {

    public static boolean esPar(int numero) {
        return numero % 2 == 0;
    }

    public static void main(String[] args) {

        int numero = 8;

        if (esPar(numero)) {
            System.out.println("El número " + numero + " es par.");
        } else {
            System.out.println("El número " + numero + " es impar.");
        }

    }
}