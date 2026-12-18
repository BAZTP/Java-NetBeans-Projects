/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package listas;
import java.util.Scanner;
/**
 *
 * @author Bryan Zambrano
 */
class Nodo {
    int valor;
    Nodo siguiente;
    Nodo anterior;

    public Nodo(int valor) {
        this.valor = valor;
        this.siguiente = null;
        this.anterior = null;
    }
}
class ListaDoble {
    private Nodo inicio;
    private Nodo fin;

    public ListaDoble() {
        this.inicio = null;
        this.fin = null;
    }

    public boolean estaVacia() {
        return inicio == null;
    }

    public void agregarAlInicio(int valor) {
        Nodo nuevoNodo = new Nodo(valor);
        if (estaVacia()) {
            inicio = nuevoNodo;
            fin = nuevoNodo;
        } else {
            nuevoNodo.siguiente = inicio;
            inicio.anterior = nuevoNodo;
            inicio = nuevoNodo;
        }
    }

    public void agregarAlFinal(int valor) {
        Nodo nuevoNodo = new Nodo(valor);
        if (estaVacia()) {
            inicio = nuevoNodo;
            fin = nuevoNodo;
        } else {
            nuevoNodo.anterior = fin;
            fin.siguiente = nuevoNodo;
            fin = nuevoNodo;
        }
    }

    public void eliminarInicio() {
        if (!estaVacia()) {
            inicio = inicio.siguiente;
            if (inicio != null) {
                inicio.anterior = null;
            } else {
                fin = null;
            }
        }
    }

    public void eliminarFinal() {
        if (!estaVacia()) {
            fin = fin.anterior;
            if (fin != null) {
                fin.siguiente = null;
            } else {
                inicio = null;
            }
        }
    }

    public void eliminarNodo(int valor) {
        Nodo nodoActual = inicio;

        while (nodoActual != null) {
            if (nodoActual.valor == valor) {
                if (nodoActual == inicio) {
                    eliminarInicio();
                } else if (nodoActual == fin) {
                    eliminarFinal();
                } else {
                    nodoActual.anterior.siguiente = nodoActual.siguiente;
                    nodoActual.siguiente.anterior = nodoActual.anterior;
                }
                System.out.println("Se eliminó el nodo con valor: " + valor);
                return;
            }
            nodoActual = nodoActual.siguiente;
        }

        System.out.println("No se encontró el valor en la lista.");
    }

    public Nodo obtenerNodo(int valor) {
        Nodo nodoActual = inicio;

        while (nodoActual != null) {
            if (nodoActual.valor == valor) {
                return nodoActual;
            }
            nodoActual = nodoActual.siguiente;
        }

        return null;
    }

    public void agregarEnPosicion(int valor, int posicion) {
        Nodo nuevoNodo = new Nodo(valor);
        if (posicion <= 0) {
            nuevoNodo.siguiente = inicio;
            inicio.anterior = nuevoNodo;
            inicio = nuevoNodo;
        } else {
            Nodo nodoActual = inicio;
            int contador = 0;
            while (nodoActual != null && contador < posicion - 1) {
                nodoActual = nodoActual.siguiente;
                contador++;
            }
            if (nodoActual == null) {
                System.out.println("La posición especificada es mayor que el tamaño de la lista.");
                return;
            }
            nuevoNodo.siguiente = nodoActual.siguiente;
            if (nodoActual.siguiente != null) {
                nodoActual.siguiente.anterior = nuevoNodo;
            }
            nodoActual.siguiente = nuevoNodo;
            nuevoNodo.anterior = nodoActual;
        }
    }

    public void mostrarLista() {
        Nodo nodoActual = inicio;
        while (nodoActual != null) {
            System.out.print(nodoActual.valor + " ");
            nodoActual = nodoActual.siguiente;
        }
        System.out.println();
    }
}

public class Listas {
    public static void main(String[] args) {
        ListaDoble lista = new ListaDoble();
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("=== Menú ===");
            System.out.println("1. Agregar al inicio");
            System.out.println("2. Agregar al final");
            System.out.println("3. Eliminar un valor");
            System.out.println("4. Visualizar nodo");
            System.out.println("5. Mostrar lista");
            System.out.println("6. Agregar en posición");
            System.out.println("7. Agregar en posición específica");
            System.out.println("0. Salir");
            System.out.print("Ingrese una opción: ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese el valor a agregar al inicio: ");
                    int valorInicio = scanner.nextInt();
                    lista.agregarAlInicio(valorInicio);
                    break;
                case 2:
                    System.out.print("Ingrese el valor a agregar al final: ");
                    int valorFinal = scanner.nextInt();
                    lista.agregarAlFinal(valorFinal);
                    break;
                case 3:
                    System.out.print("Ingrese el valor a eliminar: ");
                    int valorEliminar = scanner.nextInt();
                    lista.eliminarNodo(valorEliminar);
                    break;
                case 4:
                    System.out.print("Ingrese el valor del nodo a visualizar: ");
                    int valorNodo = scanner.nextInt();
                    Nodo nodo = lista.obtenerNodo(valorNodo);
                    if (nodo != null) {
                        System.out.println("Nodo encontrado. Valor: " + nodo.valor);
                    } else {
                        System.out.println("Nodo no encontrado en la lista.");
                    }
                    break;
                case 5:
                    System.out.print("Lista actual: ");
                    lista.mostrarLista();
                    break;
                case 6:
                    System.out.print("Ingrese el valor a agregar: ");
                    int valorAgregar = scanner.nextInt();
                    System.out.print("Ingrese la posición donde desea agregarlo: ");
                    int posicion = scanner.nextInt();
                    lista.agregarEnPosicion(valorAgregar, posicion);
                    break;
                case 7:
                    System.out.print("Ingrese el valor a agregar: ");
                    int valorAgregarPosicion = scanner.nextInt();
                    System.out.print("Ingrese la posición específica donde desea agregarlo: ");
                    int posicionEspecifica = scanner.nextInt();
                    lista.agregarEnPosicion(valorAgregarPosicion, posicionEspecifica);
                    break;
                case 0:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción inválida. Intente nuevamente.");
                    break;
            }
        } while (opcion != 0);

        scanner.close();
    }
}
