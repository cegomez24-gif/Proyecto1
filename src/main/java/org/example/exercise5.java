package org.example;

import java.util.Scanner;

public class exercise5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] nombres = {"Camilo", "Juan", "Jose", "Maria", "Daniela"};
        String[] telefonos = {"1111", "2222", "3333", "4444", "5555"};

        //Para mostrar toda la agenda
        System.out.println("Esta es la Agenda Telefónica:");
        for (int i = 0; i < nombres.length; i++) {
            System.out.println(nombres[i] + " -> " + telefonos[i]);
        }

        //Para buscar numero de telefono
        System.out.print("\nIngrese el nombre a buscar: ");
        String buscar = scanner.nextLine();
        boolean encontrado = false;

        for (int i = 0; i < nombres.length; i++) {
            if (nombres[i].equalsIgnoreCase(buscar)) {
                System.out.println("El teléfono de " + nombres[i] + " es: " + telefonos[i]);
                encontrado = true;

                //Actualizar número de telefono
                System.out.print("Ingresa el nuevo número para " + nombres[i] + ": ");
                telefonos[i] = scanner.nextLine();
                System.out.println("Este es el numero de telefono actualizado correctamente.");
                break;
            }
        }

        if (!encontrado) {
            System.out.println("Contacto no encontrado.");
        }

        scanner.close();
    }



}
