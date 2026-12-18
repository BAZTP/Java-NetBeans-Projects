/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication114;
import java.util.*;
/**
 *
 * @author Bryan Zambrano
 */
public class JavaApplication114 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
       int v[]={6,5,3,1,8,7,2,4};
        Ordenamiento ao=new Ordenamiento();
        System.out.println("El vector original");
        ao.mostrar(v);
        System.out.println("El vector ordenado");
        ao.burbuja(v);
        ao.mostrar(v);
        System.out.println("Ingrese numero a buscar");
        int busqueda = 0;
       busqueda = sc.nextInt();
       // ao.busquedaSecuencial(v, busqueda);
       if(ao.busquedaBinaria(v, busqueda)==-1){
        System.out.println("No existe el dato en el vector");
       }else 
        System.out.println("El dato se encuentra en la posicion "+ao.busquedaBinaria(v,busqueda));
       
      //Caracter
      String paises []={"Ecuador","Argentina","Panama"};
        System.out.println("El vector original");
        ao.mostrarString(paises);
        System.out.println("El vector ordenado");
        ao.ordenarString(paises);
       ao.mostrarString(paises);
  
      

    }
    
}
