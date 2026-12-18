/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package vector;

/**
 *
 * @author alumnos
 */
public class Vector {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int v[]={6,5,3,1,8,7,2,4};
        String paises []={"Ecuador","Argentina","Panama"};
        algoritmosOrdenamiento ao=new algoritmosOrdenamiento();
        System.out.println("El vector original");
        
        ao.mostrar(v);
        System.out.println("El vector ordenado");
        //System.out.println("Burbuja");
        //ao.burbuja(v);
        ao.insercion(v);
       //ao.ordenarString(paises);
      //ao.mostrar(v);
       //ao.mostrarString(paises);
      //ao.quick(v, 0, 6);
      ao.mostrar(v);
        System.out.println("Factorial:");
        System.out.println(ao.factorial(8));
        System.out.println("Fibonacci:");
        System.out.println(ao.fibonacci(9));
        System.out.println("Potencia:");
        System.out.println(ao.potencia(2,5));
        System.out.println("Elemento e mayor de un vector:");
        System.out.println("Elemento e menor de un vector:");
        System.out.println("Suma de los elementos:");
        
    }
    
}
