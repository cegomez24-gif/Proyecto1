package org.example;

import java.util.Scanner;

public class exercise2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //Vector tipo string con los 6 productos
        String[] productos = {"Tomate","Platano","Manzana","Uvas","Fresas","Mangos"};

        //Mostrando la lista completa de los 6 productos
        System.out.println("Esta es la lista de los productos que estan disponibles: ");
        for (String producto : productos) {
            System.out.println(producto);
        }

        //Para buscar los productos
        System.out.println("Ingresa por favor el nombre del producto que quieres buscar: ");
        String buscar = scanner.nextLine();
        boolean encontrado = false;
        for (String producto : productos) {
            if (producto.equalsIgnoreCase(buscar)) {
                System.out.println("Este es el producto encontrado: " + producto);
                encontrado = true;
                break;
            }
        }
        if (!encontrado) System.out.println("El producto no ha sido encontrado");

        //Para eliminar el producto
        System.out.print("Eliminar producto: ");
        String eliminar = scanner.nextLine();
        for (int i = 0; i < productos.length; i++) {
            if (productos[i].equalsIgnoreCase(eliminar)) {
                productos[i] = "Agotado";
                break;
            }
        }

        System.out.println("Esta es la lista actualizada de los productos: ");
        for (String producto : productos) {
            System.out.println(producto);
        }

        scanner.close();

    }
}
