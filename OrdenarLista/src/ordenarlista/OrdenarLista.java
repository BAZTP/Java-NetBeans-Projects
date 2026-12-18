/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ordenarlista;

/**
 *
 * @author Bryan Zambrano
 */

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class OrdenarLista {
    public static void main(String[] args) {
        List<Integer> numeros = new ArrayList<>();
        numeros.add(5);
        numeros.add(2);
        numeros.add(8);
        numeros.add(1);
        numeros.add(10);

        // Ordenar la lista en forma ascendente
        Collections.sort(numeros);

        System.out.println("Lista ordenada en forma ascendente: " + numeros);

        // Ordenar la lista en forma descendente utilizando un comparador personalizado
        Collections.sort(numeros, Collections.reverseOrder());

        System.out.println("Lista ordenada en forma descendente: " + numeros);
    }
}
