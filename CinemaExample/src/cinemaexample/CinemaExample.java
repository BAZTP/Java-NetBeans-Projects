/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cinemaexample;
import java.util.*;
/**
 *
 * @author Bryan Zambrano
 */

import java.util.*;

// Clase que representa una película
class Movie {
    private String title;
    private String genre;
    private int rating;

    public Movie(String title, String genre, int rating) {
        this.title = title;
        this.genre = genre;
        this.rating = rating;
    }

    public String getTitle() {
        return title;
    }

    public String getGenre() {
        return genre;
    }

    public int getRating() {
        return rating;
    }

    @Override
    public String toString() {
        return title + " (" + genre + ") - Rating: " + rating;
    }
}

public class CinemaExample {
    private static List<Movie> movies = new ArrayList<>();
    private static Stack<Movie> movieStack = new Stack<>();
    private static Queue<Movie> seatReservationQueue = new LinkedList<>();

    private static void initializeMovies() {
        movies.add(new Movie("The Shawshank Redemption", "Drama", 7));
        movies.add(new Movie("The Godfather", "Crime", 9));
        movies.add(new Movie("The Dark Knight", "Action", 8));
        movies.add(new Movie("Inception", "Sci-Fi", 8));
        movies.add(new Movie("Pulp Fiction", "Crime", 8));
    }

    private static void printMenu() {
        System.out.println("\nCinema Menu");
        System.out.println("1. Buscar una película por título");
        System.out.println("2. Ordenar películas por calificación");
        System.out.println("3. Agregar película a la lista de deseos");
        System.out.println("4. Reserva un asiento para una película");
        System.out.println("5. Salir");
        
        
    }

    public static void main(String[] args) {
        initializeMovies();
        Scanner scanner = new Scanner(System.in);
        boolean exit = false;

        while (!exit) {
            printMenu();
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume the newline character

            switch (choice) {
                case 1:
                    System.out.print("Ingrese el título de la película para buscar: ");
                    String searchTitle = scanner.nextLine();
                    Movie foundMovie = CinemaAlgorithms.linearSearchMovie(movies, searchTitle);
                    if (foundMovie != null) {
                        System.out.println("Película encontrada: " + foundMovie);
                    } else {
                        System.out.println("Película no encontrada: " + searchTitle);
                    }
                    break;

                case 2:
                    List<Movie> sortedMovies = new ArrayList<>(movies);
                    CinemaAlgorithms.bubbleSortByRating(sortedMovies);
                    System.out.println("Películas ordenadas por clasificación:");
                    for (Movie movie : sortedMovies) {
                        System.out.println(movie);
                    }
                    break;

                case 3:
                    System.out.print("Ingrese el título de la película para agregar a la lista de deseos: ");
                    String wishlistTitle = scanner.nextLine();
                    Movie movieToAdd = CinemaAlgorithms.linearSearchMovie(movies, wishlistTitle);
                    if (movieToAdd != null) {
                        movieStack.push(movieToAdd);
                        System.out.println(movieToAdd.getTitle() + " añadido a la lista de deseos.");
                    } else {
                        System.out.println("Película no encontrada: " + wishlistTitle);
                    }
                    break;

                case 4:
                    System.out.print("Ingrese el título de la película para reservar un asiento: ");
                    String reservationTitle = scanner.nextLine();
                    Movie movieToReserve = CinemaAlgorithms.linearSearchMovie(movies, reservationTitle);
                    if (movieToReserve != null) {
                        seatReservationQueue.add(movieToReserve);
                        System.out.println("Asiento reservado para:" + movieToReserve.getTitle());
                    } else {
                        System.out.println("Película no encontrada:" + reservationTitle);
                    }
                    break;

                case 5:
                    exit = true;
                    System.out.println("Saliendo del cine.");
                    break;

                default:
                    System.out.println("Elección no válida. Inténtalo de nuevo.");
                    break;
            }
        }

        scanner.close();
    }
}
