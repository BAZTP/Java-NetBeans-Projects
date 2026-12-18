/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bryanzambranoexamenestructuradedatos;

import java.util.*;

/**
 *
 * @author Bryan Zambrano
 */
public class BryanZambranoExamenEstructuradeDatos {
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
         Scanner leer=new Scanner(System.in);
        int opc=1;
        do{
        do{
        System.out.println("1. Metodo de Ordenamiento HeapSort");
        System.out.println("2.Arreglo 1. HearSort  ");
        System.out.println("3.Arreglo 2 Quick sort  ");
        System.out.println("4.Salir ");
        System.out.print("Escoga una opcion: ");
        System.out.println("");
        opc=leer.nextInt();
        }while(opc >=5||opc<=0);
        switch(opc){
        case 1:
           int arr[] = { 1, 3, 8, 5, 6, 0 };
           HeapSort hs = new HeapSort();
           System.out.println("Matriz ordenada :HeapSort");
           hs.printArray(arr);
           hs.sort(arr);
           break;
        case 2:
          //Elabore un programa Java que usando arreglos genere veinte y cinco mil 
          //(25000) números aleatorios entre -1000 y 1000, los almacene en el arreglo
          //y luego los ordene comparando 2 métodos de ordenamiento según la tabla adjunta.
          int min = -1000;
          int max = 1000;
          int numero;
          Scanner Ingresar=new Scanner(System.in);
          System.out.println("Ingresar");
          numero=Ingresar.nextInt();
          for(var i=0;i<numero;i++){
          int A[]=new int[numero];
          A[i]=(int)(Math.random()*max+min);
          System.out.println("Arreglo"+i+"="+A[i]);
          }
       
         break;
        case 3:
           int v[] = {6, 5, 3, 1, 8, 7, 2, 4};
         HeapSort ao = new  HeapSort();
         System.out.println("Algoritmos de Ordenamiento");
         System.out.println("El vector original");
          ao.mostrar(v);
          System.out.println("Metodo Quick");
          ao.AlgoritmoQuick(v);
          ao.mostrar(v); 
         break;
        default:
           System.out.println("");
           break;
      
    }    
    }while(opc!=4); 
    }
    }
