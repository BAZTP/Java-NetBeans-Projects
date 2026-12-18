/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cinema;
import java.util.*;
/**
 *
 * @author Bryan Zambrano
 */
public class Cinema {
    private int[][] seats;

    public Cinema(int rows, int cols) {
        seats = new int[rows][cols];
    }

    // Búsqueda de asientos disponibles
    public List<Seat> findAvailableSeats() {
        List<Seat> availableSeats = new ArrayList<>();
        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {
                if (seats[i][j] == 0) {
                    availableSeats.add(new Seat(i, j));
                }
            }
        }
        return availableSeats;
    }

    // Ordenamiento de asientos por una cierta regla (ejemplo: por número de fila)
    public void sortSeats(Comparator<Seat> comparator) {
        List<Seat> allSeats = new ArrayList<>();
        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {
                allSeats.add(new Seat(i, j));
            }
        }
        allSeats.sort(comparator);

        int index = 0;
        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {
                seats[i][j] = allSeats.get(index++).occupied ? 1 : 0;
            }
        }
    }

    // Clase interna para representar un asiento
    private class Seat {
        private int row;
        private int col;
        private boolean occupied;

        public Seat(int row, int col) {
            this.row = row;
            this.col = col;
            this.occupied = seats[row][col] == 1;
        }

        @Override
        public String toString() {
            return "(Row: " + row + ", Col: " + col + ", Occupied: " + occupied + ")";
        }
    }

    // Clase que representa una pila de tickets vendidos
    static class TicketStack {
        private Stack<String> ticketStack;

        public TicketStack() {
            ticketStack = new Stack<>();
        }

        public void sellTicket(String ticket) {
            ticketStack.push(ticket);
        }

        public String getLastTicket() {
            if (ticketStack.isEmpty()) {
                return "No tickets sold yet.";
            }
            return ticketStack.peek();
        }
    }

    // Clase que representa una cola de espera para comprar tickets
    static class TicketQueue {
        private Queue<String> ticketQueue;

        public TicketQueue() {
            ticketQueue = new LinkedList<>();
        }

        public void addToQueue(String ticket) {
            ticketQueue.add(ticket);
        }

        public String getNextInQueue() {
            if (ticketQueue.isEmpty()) {
                return "No one in the queue.";
            }
            return ticketQueue.peek();
        }
    }

    public static void main(String[] args) {
        // Crear una sala de cine de 5 filas y 7 columnas
        Cinema cinema = new Cinema(5, 7);

        // Búsqueda de asientos disponibles
        List<Cinema.Seat> availableSeats = cinema.findAvailableSeats();
        System.out.println("Asientos disponibles: " + availableSeats);

        // Ordenamiento de asientos por número de fila
        cinema.sortSeats(Comparator.comparingInt(seat -> seat.row));
        System.out.println("Asientos ordenados por número de fila:");
        for (int i = 0; i < cinema.seats.length; i++) {
            System.out.println(Arrays.toString(cinema.seats[i]));
        }

        // Ejemplo de uso de la pila de tickets vendidos
        TicketStack ticketStack = new TicketStack();
        ticketStack.sellTicket("Ticket 1");
        ticketStack.sellTicket("Ticket 2");
        ticketStack.sellTicket("Ticket 3");
        System.out.println("Último ticket vendido: " + ticketStack.getLastTicket());

        // Ejemplo de uso de la cola de espera para comprar tickets
        TicketQueue ticketQueue = new TicketQueue();
        ticketQueue.addToQueue("Persona 1");
        ticketQueue.addToQueue("Persona 2");
        ticketQueue.addToQueue("Persona 3");
        System.out.println("Siguiente en la cola: " + ticketQueue.getNextInQueue());
    }
}
