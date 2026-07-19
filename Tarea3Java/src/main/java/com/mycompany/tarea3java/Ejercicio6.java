package com.mycompany.tarea3java;

/**
 * @author Daniela Mariana Sanchez Alava
 */
public class Ejercicio6 {

    public static int obtenerNumero() {

        int numero = (int) (Math.random() * 100) + 1;
        return numero;

    }

    public static void main(String[] args) {

        System.out.println("Número aleatorio: " + obtenerNumero());

    }
}