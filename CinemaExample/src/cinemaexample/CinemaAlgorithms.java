/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cinemaexample;
import java.util.*;
/**
 *
 * @author Bryan Zambrano
 */
public class CinemaAlgorithms {
    


    // Búsqueda lineal de una película por título
    public static Movie linearSearchMovie(List<Movie> movies, String targetTitle) {
        for (Movie movie : movies) {
            if (movie.getTitle().equalsIgnoreCase(targetTitle)) {
                return movie;
            }
        }
        return null; // Película no encontrada
    }

    // Ordenamiento de películas por clasificación (rating) usando burbuja
    public static void bubbleSortByRating(List<Movie> movies) {
        int n = movies.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (movies.get(j).getRating() > movies.get(j + 1).getRating()) {
                    // Intercambiar películas si están en el orden incorrecto
                    Movie temp = movies.get(j);
                    movies.set(j, movies.get(j + 1));
                    movies.set(j + 1, temp);
                }
            }
        }
    }
}