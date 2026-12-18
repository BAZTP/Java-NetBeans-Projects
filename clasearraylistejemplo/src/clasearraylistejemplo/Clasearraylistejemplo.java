/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package clasearraylistejemplo;
import java.util.ArrayList;

/**
 *
 * @author Bryan Zambrano
 */
public class Clasearraylistejemplo {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        ArrayList<String> array = new ArrayList<String>();
        for(int i=1;i<=10;i++){
        array.add("Mensaje "+i);
        }
    System.out.println("Elementos del array:");
    String mensaje;
    for(int i=0;i<array.size();i++){
        mensaje=array.get(i);
        System.out.println(mensaje);
    }
    array.add(5, "Mensaje insertado");
    System.out.println("Elementos del array después de insertar:");
    for(int i=0;i<array.size();i++){
        mensaje=array.get(i);
        System.out.println(mensaje);
    }
    array.remove(0);
    System.out.println("Elementos del array después de remover:");
    for(int i=0;i<array.size();i++){
        mensaje=array.get(i);
        System.out.println(mensaje);    }
    String x=array.get(6);
    System.out.println(x);
    if (array.contains(x)){
        System.out.println("SI existe el elemento en la lista");
    }
    else{
        System.out.println("NO existe el elemento en la lista");
    }    
 }
}
    

