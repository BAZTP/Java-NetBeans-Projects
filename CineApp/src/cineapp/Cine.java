/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cineapp;

/**
 *
 * @author Bryan Zambrano
 */
public class Cine {
    private Cola<String> colaEspera;
    private Pila<String> pilaAsientos;
    private ListaDoble<String> listaClientes;

    public Cine() {
        colaEspera = new Cola<>();
        pilaAsientos = new Pila<>();
        listaClientes = new ListaDoble<>();
    }

    public void agregarCliente(String nombre) {
        colaEspera.encolar(nombre);
    }

    public String atenderCliente() {
        return colaEspera.desencolar();
    }

    public void reservarAsiento(String nombre) {
        pilaAsientos.apilar(nombre);
    }

    public String liberarAsiento() {
        return pilaAsientos.desapilar();
    }

    public void registrarCliente(String nombre) {
        listaClientes.agregarAlFinal(nombre);
    }

    public void eliminarCliente(String nombre) {
        listaClientes.eliminar(nombre);
    }

    public void mostrarListaClientes() {
        listaClientes.mostrarLista();
    }
}
