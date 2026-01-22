package com.mycompany.colacircularestaticamvc.view;

import java.util.Scanner;

public class ColaView {
    private final Scanner scanner;

    public ColaView() {
        this.scanner = new Scanner(System.in);
    }


    public int tamañoCola() {
        System.out.println("\n--- TAMAÑO DE LA COLA CIRCULAR (MVC) ---");
        System.out.println("1. Insertar tamaño de la cola");
        System.out.println("2. Salir");
        System.out.print("Seleccione una opción: ");

        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public int mostrarMenu() {
        System.out.println("\n--- COLA CIRCULAR (MVC) ---");
        System.out.println("1. Insertar elemento");
        System.out.println("2. Eliminar elemento");
        System.out.println("3. Ver estado visual");
        System.out.println("4. Ver el tope (peek)");
        System.out.println("5. Salir");
        System.out.print("Opción: ");
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public int pedirTamañoCola() {
        System.out.print("Ingrese el tamaño de la cola: ");
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("! Error: Ingrese un número válido.");
            return 0;
        }
    }

    public int pedirDato() {
        System.out.print("Ingrese número: ");
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (Exception e) {
            return 0;
        }
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(">> " + mensaje);
    }

    public void mostrarElemento(String accion, int elemento) {
        System.out.println(">> Elemento " + accion + ": [" + elemento + "]");
    }

    // Método visual actualizado para entender la circularidad
    public void mostrarCola(int[] arreglo, int frente, int fin, int cantidad) {
        System.out.println("\nRepresentación del Arreglo Físico:");
        System.out.print("[ ");
        
        for (int i = 0; i < arreglo.length; i++) {
            boolean esDatoValido = false;

            if (cantidad > 0) {
                if (frente <= fin) {
                    // Caso normal: datos continuos (ej: indices 2,3,4)
                    if (i >= frente && i <= fin) esDatoValido = true;
                } else {
                    // Caso circular: datos en los extremos (ej: indices 4,0,1)
                    if (i >= frente || i <= fin) esDatoValido = true;
                }
            }

            if (esDatoValido) {
                System.out.print(arreglo[i] + " ");
            } else {
                System.out.print(". "); // Espacio libre
            }
        }
        System.out.println("]");
        System.out.println("Frente: " + frente + " | Fin: " + fin + " | Elementos: " + cantidad);
    }
}