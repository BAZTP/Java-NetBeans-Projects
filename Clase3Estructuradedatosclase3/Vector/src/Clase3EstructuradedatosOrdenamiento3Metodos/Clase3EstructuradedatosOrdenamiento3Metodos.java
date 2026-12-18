/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Clase3EstructuradedatosOrdenamiento3Metodos;

/**
 *
 * @author alumnos
 */
public class Clase3EstructuradedatosOrdenamiento3Metodos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int v[]={6,5,3,1,8,7,2,4};
        String paises []={"Ecuador","Argentina","Panama"};
        AlgoritmosOrdenamiento ao=new AlgoritmosOrdenamiento();
        System.out.println("El vector original");
        ao.mostrar(v);
        System.out.println("El vector ordenado");
        System.out.println("El vector ordenado  metodo 1");
        ao.burbuja(v);
        ao.mostrar(v);
        System.out.println("El vector ordenado  metodo 2");
        ao.insercion(v);
        ao.mostrar(v);
        System.out.println("El vector ordenado  metodo 3");
        ao.ordenarString(paises);
        ao.mostrar(v);
        ao.mostrarString(paises);
        
    }
    
}
