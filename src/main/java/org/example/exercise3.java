package org.example;

import java.util.Scanner;

public class exercise3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] ventas = new double[7];
        double total = 0;

        //Ventas registradas
        System.out.println("Ingrese las ventas de los 7 días:");
        for (int i = 0; i < 7; i++) {
            System.out.print("Día " + (i + 1) + ": ");
            ventas[i] = scanner.nextDouble();
            total += ventas[i];
        }

        //Ventas, total y promedio
        System.out.println("\nVentas registradas:");
        for (int i = 0; i < 7; i++) {
            System.out.println("Día " + (i + 1) + ": $" + ventas[i]);
        }

        double promedio = total / 7;
        System.out.println("\nTotal de ventas: $" + total);
        System.out.println("El Promedio semanal es de: $" + promedio);

        //Dia con mayor y menor venta
        double mayor = ventas[0], menor = ventas[0];
        int diaMayor = 1, diaMenor = 1;

        for (int i = 1; i < 7; i++) {
            if (ventas[i] > mayor) {
                mayor = ventas[i];
                diaMayor = i + 1;
            }
            if (ventas[i] < menor) {
                menor = ventas[i];
                diaMenor = i + 1;
            }
        }

        System.out.println("\nDía con mayor venta: Día " + diaMayor + " ($" + mayor + ")");
        System.out.println("Día con menor venta: Día " + diaMenor + " ($" + menor + ")");

        scanner.close();
    }
}
