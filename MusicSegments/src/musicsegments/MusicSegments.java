/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package musicsegments;
import java.util.*;
/**
 *
 * @author Bryan Zambrano
 */
public class MusicSegments {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
          String[] rockSongs = {"Me dedique a perderte", "Matalas", "Hoy tengo ganas de ti", "Caballero", "Mariposa traicionera"};
        String[] popSongs = {"Nuestro juramento", "Ayer y Hoy", "Odiame", "No me toquen ese vals", "Te esperaré"};
        String[] hipHopSongs = {"un x100to", "Me Porto Bonito", "Ojitos Lindos"};
        String[] electronicSongs = {"Bailando", "Hero", "Duele el corazón", "Ring My Bells"};
        String[] jazzSongs = {"Bajo el agua", "Afuera del planeta", "La distancia"};
        Map<String, String[]> musicSegments = new HashMap<>();
        musicSegments.put("Alejandro F", rockSongs);
        musicSegments.put("Julio Jaramillo", popSongs);
        musicSegments.put("Bad Bunny", hipHopSongs);
        musicSegments.put("Enrique Iglesias", electronicSongs);
        musicSegments.put("Manuel Medrano", jazzSongs);

        Scanner scanner = new Scanner(System.in);
        
        int choice;
        do {
            System.out.println("Menu:");
            System.out.println("1. Buscar por autor.");
            System.out.println("2. Buscar por canción.");
            System.out.println("3. Mostrar todas las canciones y autores.");
            System.out.println("4. Salir");
            System.out.print("Ingrese su opción: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // Consume the newline character left by nextInt()

            switch (choice) {
                case 1:
                    System.out.print("Ingrese el nombre del autor: ");
                    String authorName = scanner.nextLine();
                    String[] selectedSegment = musicSegments.getOrDefault(authorName, new String[0]);
                    if (selectedSegment.length > 0) {
                        System.out.println("Canciones de " + authorName + ":");
                        for (String song : selectedSegment) {
                            System.out.println(song);
                        }
                    } else {
                        System.out.println("No se encontraron canciones para el autor ingresado.");
                    }
                    break;

                case 2:
                    String[] autores = {"Alejandro F"};
        String[] autoress = {"Julio Jaramillo"};
        String[] autoresss = {"Bad Bunny"};
        String[] autoressss = {"Enrique Iglesias"};
        String[] autoresssss = {"Manuel Medrano"};
        
         Map<String, String[]> music = new HashMap<>();
         
         music.put("Bajo el agua",autoresssss);
         music.put("Afuera del planeta",autoresssss);
         music.put("La distancia",autoresssss);
 

         music.put("Bailando",autoressss);
         music.put("Hero", autoressss);
         music.put("Duele el corazón", autoressss);
         music.put("Ring My Bells", autoressss);
         
         
         music.put("un x100toe", autoresss);
         music.put("Me Porto Bonito", autoresss);
         music.put("Ojitos Lindos", autoresss);

         
         music.put("Me dedique a perderte", autores);
         music.put("Matalas", autores);
         music.put("Hoy tengo ganas de ti", autores);
         music.put("Caballer", autores);
         music.put("Mariposa traicioner", autores);
         
         music.put("Nuestro juramento", autoress);
         music.put("Ayer y Hoy", autoress);
         music.put("Odiame", autoress);
         music.put("No me toquen ese vals", autoress);
         music.put("Te esperaré", autoress);
         
         
         System.out.print("Ingrese el nombre la cancion: ");
        String cancion = scanner.nextLine();
        String[] selected = music.getOrDefault(cancion, new String[0]);
        if (selected.length > 0) {
            System.out.println("Autor de  " + cancion + ":");
            for (String song : selected) {
                System.out.println(song);
            }
        } else {
            System.out.println("No se encontraron el autor");
        }
                    break;

                case 3:
                    System.out.println("Lista de canciones y autores:");
                    displayAllSongsAndAuthors(musicSegments);
                    break;

                case 4:
                    System.out.println("Saliendo del programa. ¡Hasta luego!");
                    break;

                default:
                    System.out.println("Opción inválida. Intente nuevamente.");
            }
        } while (choice != 4);
    }

    private static void displayAllSongsAndAuthors(Map<String, String[]> musicSegments) {
        for (Map.Entry<String, String[]> entry : musicSegments.entrySet()) {
            String author = entry.getKey();
            String[] songs = entry.getValue();
            System.out.println("Autor: " + author);
            System.out.println("Canciones:");
            for (String song : songs) {
                System.out.println("- " + song);
            }
            System.out.println();
        }
    }
}
