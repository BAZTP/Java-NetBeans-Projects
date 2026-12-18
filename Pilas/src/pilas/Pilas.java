/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pilas;
import java.util.Scanner;
import java.util.Stack;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
/**
 *
 * @author Bryan Zambrano
 */
public class Pilas {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Stack<Integer> pila = new Stack<>();

        int opcion;
        do {
            System.out.println("-------- Menú de Pilas --------");
            System.out.println("1. Agregar valor a la pila");
            System.out.println("2. Eliminar valor de la pila (último ingresado)");
            System.out.println("3. Eliminar valor específico de la pila");
            System.out.println("4. Ordenar pila en orden ascendente");
            System.out.println("5. Ordenar pila en orden descendente");
            System.out.println("6. Mostrar la pila");
            System.out.println("7. Salir");
            System.out.print("Elija una opción: ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese el valor a agregar: ");
                    int valor = scanner.nextInt();
                    pila.push(valor);
                    System.out.println("Valor agregado a la pila.");
                    break;
                case 2:
                    if (!pila.isEmpty()) {
                        int valorEliminado = pila.pop();
                        System.out.println("Valor eliminado de la pila: " + valorEliminado);
                    } else {
                        System.out.println("La pila está vacía, no se puede eliminar ningún valor.");
                    }
                    break;
                case 3:
                    if (!pila.isEmpty()) {
                        System.out.print("Ingrese el valor a eliminar: ");
                        int valorEliminar = scanner.nextInt();
                        Stack<Integer> pilaAux = new Stack<>();

                        while (!pila.isEmpty()) {
                            int elemento = pila.pop();
                            if (elemento != valorEliminar) {
                                pilaAux.push(elemento);
                            }
                        }

                        while (!pilaAux.isEmpty()) {
                            pila.push(pilaAux.pop());
                        }

                        if (pila.isEmpty()) {
                            System.out.println("El valor no existe en la pila.");
                        } else {
                            System.out.println("Valor eliminado de la pila.");
                        }
                    } else {
                        System.out.println("La pila está vacía.");
                    }
                    break;
                case 4:
                    if (!pila.isEmpty()) {
                        Stack<Integer> pilaAscendente = new Stack<>();
                        for (Integer elemento : pila) {
                            pilaAscendente.push(elemento);
                        }
                        System.out.println("Pila ordenada  (sin el valor eliminado): " + pilaAscendente);
                    } else {
                        System.out.println("La pila está vacía.");
                    }
                    break;
                case 5:
                   if (!pila.isEmpty()) {
                        Stack<Integer> pilaDescendente = new Stack<>();
                        for (Integer elemento : pila) {
                            pilaDescendente.push(elemento);
                        }
                        System.out.print("Pila ordenada  (sin el valor eliminado): ");
                        while (!pilaDescendente.isEmpty()) {
                            System.out.print(pilaDescendente.pop() + " ");
                        }
                        System.out.println();
                    } else {
                        System.out.println("La pila está vacía.");
                    }
                    break;
                    
                case 6:
                    if (!pila.isEmpty()) {
                        System.out.println("Contenido de la pila (sin el valor eliminado): " + pila);
                    } else {
                        System.out.println("La pila está vacía.");
                    }
                    break;
                case 7:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción inválida. Por favor, ingrese una opción válida.");
                    break;
            }

        } while (opcion != 7);

        scanner.close();
    }
}
