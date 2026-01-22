package com.mycompany.colacircularestaticamvc.controller;

import com.mycompany.colacircularestaticamvc.model.ColaModel;
import com.mycompany.colacircularestaticamvc.view.ColaView;

public class ColaController {

    private ColaModel modelo;
    private final ColaView vista;

    public ColaController(ColaView vista) {
        this.vista = vista;
    }

    public void menuTamañoCola() {
        boolean salir = false;

        do {
            int opcion = vista.tamañoCola();
            switch (opcion) {

                case 1:
                    int tamaño = vista.pedirTamañoCola();
                    modelo = new ColaModel(tamaño);
                    vista.mostrarMensaje("Cola creada con tamaño: " + tamaño);
                    menuCola();
                    break;

                case 2:
                    vista.mostrarMensaje("Fin del programa.");
                    salir = true;
                    break;

                default:
                    vista.mostrarMensaje("Opción inválida.");
            }
        } while (!salir);
    }

    public void menuCola() {
        int opcion;

        do {
            opcion = vista.mostrarMenu();
            vista.mostrarCola(modelo.getArreglo(), modelo.getFrente(), modelo.getFin(), modelo.getCantidad());

            switch (opcion) {
                case 1:
                    if (modelo.isFull()) {
                        vista.mostrarMensaje("La cola está LLENA.");
                    } else {
                        modelo.insertar(vista.pedirDato());
                        vista.mostrarMensaje("Dato insertado.");
                    }
                    break;
                case 2:
                    if (modelo.isEmpty()) {
                        vista.mostrarMensaje("La cola está VACÍA.");
                    } else {
                        vista.mostrarMensaje("Eliminado: " + modelo.eliminar());
                    }
                    break;
                case 3:
                    vista.mostrarCola(modelo.getArreglo(), modelo.getFrente(),
                            modelo.getFin(), modelo.getCantidad());
                    break;
                case 4:
                    if (modelo.isEmpty()) {
                        vista.mostrarMensaje("La cola está vacía.");
                    } else {
                        vista.mostrarElemento("en el frente", modelo.peek());
                    }
                    break;
                case 5:
                    vista.mostrarMensaje("Regresando.");
                    break;
                default:
                    vista.mostrarMensaje("Opción inválida.");
            }

        } while (opcion != 5);
    }
}
