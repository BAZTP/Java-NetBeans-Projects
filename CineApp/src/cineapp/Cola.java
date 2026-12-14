/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cineapp;
import java.util.LinkedList;
import java.util.Queue;
/**
 *
 * @author Bryan Zambrano
 */



public class Cola<T> {
    private Queue<T> cola;

    public Cola() {
        cola = new LinkedList<>();
    }

    public void encolar(T elemento) {
        cola.add(elemento);
    }

    public T desencolar() {
        return cola.poll();
    }

    public boolean estaVacia() {
        return cola.isEmpty();
    }
}
