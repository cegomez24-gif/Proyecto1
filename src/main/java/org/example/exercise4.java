package org.example;

import java.util.Scanner;

public class exercise4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] temperaturas = new double[7];
        double suma = 0;
        //Registro de temperaturas
        System.out.println("Ingresa las temperaturas de los últimos 7 días:");
        for (int i = 0; i < 7; i++) {
            System.out.print("Día " + (i + 1) + " : ");
            temperaturas[i] = scanner.nextDouble();
            suma += temperaturas[i];
        }

        //Muestra de temperaturas y promedio
        double promedio = suma / 7;
        System.out.println("\nTemperaturas registradas:");
        for (int i = 0; i < 7; i++) {
            System.out.println("Día " + (i + 1) + ": " + temperaturas[i] + "°C");
        }
        System.out.println("\nPromedio de temperatura: " + promedio + "°C");

        //Temperaturas superior al promedio
        for (int i = 0; i < 7; i++) {
            if (temperaturas[i] > promedio) {
                System.out.println("Día " + (i + 1) + ": " + temperaturas[i] + "°C");
            }
        }

        scanner.close();

    }
}
