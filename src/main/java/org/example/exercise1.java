package org.example;

import java.util.Scanner;

public class exercise1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] calificaciones = new double[5];
        double suma = 0;
        int aprobados = 0;
        int reprobados = 0;

        //utilizando vector tipo entero para ingrear las notas;
        for (int i = 0; i < calificaciones.length; i++) {
            System.out.print("Ingresa por favor la nota del estudiante " + (i + 1) + " : ");
            calificaciones[i] = scanner.nextDouble();
            suma += calificaciones[i];
        }

        //par calcular el promedio
        double promedio = suma / calificaciones.length;
        System.out.println("El promedio seria de: " + promedio);

        for (double calificacion : calificaciones){
            if (calificacion >= 60) {
                aprobados++;
            }else {
                reprobados++;
            }
        }

        //Para imprimir por pantalla la lista de estudiantes aprobados y reprobados
        System.out.println("Este es el numero de estudiantes aprobados: " + aprobados);
        System.out.println("Este es el numero de estudiantes reprobados: " + reprobados);

        scanner.close();

    }
}









