/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication2;
import java.util.*;
/**
 *
 * @author alumnos
 */
public class JavaApplication2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int contador=0;
        int acumulador=0;
        int n;
        Scanner Entrada=new Scanner(System.in);
        System.out.println("Ingrese la cantidad de numeros naturales a sumar:");
        n=Entrada.nextInt();
        do{
            ++contador;
            acumulador+=contador;
            System.out.println(acumulador);
        }while(contador<n);
        System.out.println("Se sumaron:"+contador +"numeros");
        System.out.println("La suma de estos numeros es:"+acumulador);
        
    }
    
}
