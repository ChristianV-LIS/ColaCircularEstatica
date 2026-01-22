package com.mycompany.colacircularestaticamvc.model;

public class ColaModel {
    private final int[] arreglo;
    private final int max;
    private int frente;
    private int fin;
    private int cantidad; // Nuevo: Cuenta elementos activos para facilitar validaciones

    public ColaModel(int tamano) {
        this.max = tamano;
        this.arreglo = new int[max];
        this.frente = 0;
        this.fin = -1; // Inicializa antes del 0
        this.cantidad = 0;
    }

    public boolean insertar(int dato) {
        if (isFull()) {
            return false;
        }
        // Lógica circular: si fin llega a max-1, el siguiente es 0
        fin = (fin + 1) % max;
        arreglo[fin] = dato;
        cantidad++;
        return true;
    }

    public Integer eliminar() {
        if (isEmpty()) {
            return null;
        }
        int datoEliminado = arreglo[frente];
        // Lógica circular: si frente llega a max-1, el siguiente es 0
        frente = (frente + 1) % max;
        cantidad--;
        return datoEliminado;
    }

    public int peek() {
        if (isEmpty()) {
            return -1;
        }
        return arreglo[frente];
    }

    public boolean isEmpty() {
        return cantidad == 0;
    }

    public boolean isFull() {
        return cantidad == max;
    }

    // Getters
    public int[] getArreglo() { return arreglo; }
    public int getFrente() { return frente; }
    public int getFin() { return fin; }
    public int getCantidad() { return cantidad; }
    public int getMax() { return max; }
}