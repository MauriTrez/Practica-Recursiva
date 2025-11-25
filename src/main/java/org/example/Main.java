package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Digite la cantidad de elementos a sumar: ");
        int cantidad = sc.nextInt();

        int[] elementos = new int[cantidad];

        System.out.print("Digite los elementos a sumar separados por espacio: ");
        for (int i = 0; i < cantidad; i++) {
            elementos[i] = sc.nextInt();
        }

        Numeros numeros = new Numeros(elementos);

        System.out.println("El resultado es: " + numeros.suma());
        System.out.println("El resultado mediante suma recursiva es: " + numeros.sumaRecursiva(cantidad - 1));
        System.out.println("Elemento máximo mediante f(recursiva): " + numeros.maxElementRecursivo(0, elementos.length - 1));
        System.out.println("Máximo elemento mediante función iterativa: " + numeros.maxElmenet());

        // Implemetar arreglo de numeros random para probar la funcion de buscar maximo
    }
}
