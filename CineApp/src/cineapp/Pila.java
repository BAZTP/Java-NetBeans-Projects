/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cineapp;
import java.util.Stack;
/**
 *
 * @author Bryan Zambrano
 */

public class Pila<T> {
    private Stack<T> pila;

    public Pila() {
        pila = new Stack<>();
    }

    public void apilar(T elemento) {
        pila.push(elemento);
    }

    public T desapilar() {
        return pila.isEmpty() ? null : pila.pop();
    }

    public boolean estaVacia() {
        return pila.isEmpty();
    }
}
