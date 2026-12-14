/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cineapp;
import java.util.*;
/**
 *
 * @author Bryan Zambrano
 */



// Clase para el nodo de la lista doble
import java.util.Scanner;

public class CineApp {
    public static void main(String[] args) {
        Cine cine = new Cine();
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("***** Menú del Cine *****");
            System.out.println("1. Agregar cliente a la cola de espera");
            System.out.println("2. Atender cliente de la cola de espera");
            System.out.println("3. Reservar asiento para cliente");
            System.out.println("4. Liberar asiento");
            System.out.println("5. Registrar cliente en la lista");
            System.out.println("6. Eliminar cliente de la lista");
            System.out.println("7. Mostrar lista de clientes");
            System.out.println("0. Salir");
            System.out.print("Ingresa una opción: ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Nombre del cliente: ");
                    String nombreCliente = scanner.next();
                    cine.agregarCliente(nombreCliente);
                    break;
                case 2:
                    String clienteAtendido = cine.atenderCliente();
                    System.out.println("Cliente atendido: " + clienteAtendido);
                    break;
                case 3:
                    System.out.print("Nombre del cliente: ");
                    String nombreClienteReserva = scanner.next();
                    cine.reservarAsiento(nombreClienteReserva);
                    break;
                case 4:
                    String clienteLiberado = cine.liberarAsiento();
                    System.out.println("Asiento liberado por el cliente: " + clienteLiberado);
                    break;
                case 5:
                    System.out.print("Nombre del cliente: ");
                    String nombreNuevoCliente = scanner.next();
                    cine.registrarCliente(nombreNuevoCliente);
                    break;
                case 6:
                    System.out.print("Nombre del cliente a eliminar: ");
                    String clienteEliminar = scanner.next();
                    cine.eliminarCliente(clienteEliminar);
                    break;
                case 7:
                    System.out.println("Lista de clientes:");
                    cine.mostrarListaClientes();
                    break;
                case 0:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
    }
}
///






