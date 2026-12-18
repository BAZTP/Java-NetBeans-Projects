/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication56;
import java.util.*;
/**
 *
 * @author Bryan Zambrano
 */
public class JavaApplication56 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner leer = new Scanner(System.in);
    
    //Dado un numero n, se establece el total de clientes que tuvo la tienda de abarrotes
    System.out.println("¿Cuál es la cantidad total de clientes?"); 
    int clientes= leer.nextInt();
    
    //Estas son las variables de nombre y compra respectivamente con el uso de arreglos
    String[] nom= new String [clientes];
    double compra[]= new double [clientes];
    double precioConDescuento[]=new double [clientes];
    double todos=0;
    double mayor=0;
    String cliente =null;
    
    //Con el uso del ciclo for se lee el nombre y el total de compra de cada cliente con los arreglos previamente definidos
    for (int i=0; i<clientes; i++){
        System.out.println("");
        System.out.println("Escriba su nombre para esta compra");
        nom[i]= leer.next();
        System.out.println("Indique también cual es su monto total de compra");
        compra[i] = leer.nextDouble();
        
        //Calculo para el total con descuento del 20%
        double total=compra[i]*0.80;
        precioConDescuento[i]=total;
        //Impresion de todos los datos establecidos (por cada cliente)
        System.out.println("!Este buen fin recibe un 20% de descuento en sus compras¡");
        System.out.println("---------------------------------------------------------");
        System.out.println("Nombre asignado a su compra:"+nom[i]);
        System.out.println("Monto total a pagar:"+compra[i]);
        System.out.println("Total a pagar con descuento (promocion de buen fin):"+total);
        
        //Este metodo if se encarga de sumar todas las compras (con descuento) de cada uno de los clientes
        //para después, imprimirlos como se ve abajo
        
        todos+=total;

         } 

         for(int i=0;i<clientes;i++){
               if(precioConDescuento[i]>mayor){
                    mayor=precioConDescuento[i];
                    cliente=nom[i];
               }
         }  
            System.out.println("\nEl total con descuento de cada cliente fue de "+String.format("%.2f",todos));
            System.out.println("EL cliente que pago mas fue :"+ cliente+ " lo que pago fue "+String.format("%.2f",mayor));

        
    
}
    }
    

