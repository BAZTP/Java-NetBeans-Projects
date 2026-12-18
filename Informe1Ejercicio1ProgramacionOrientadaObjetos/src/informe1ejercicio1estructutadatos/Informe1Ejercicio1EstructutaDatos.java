/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package informe1ejercicio1estructutadatos;
import java.util.*;
/**
 *
 * @author Bryan Zambrano
 */
public class Informe1Ejercicio1EstructutaDatos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        //Realice un programa en java que determine si el número ingresado por teclado es negativo, 
        //positivo o cero y si es par o impar. 
        int numero ,residuo;
        System.out.println("Ingrese un numero:");
       Scanner Ingreso=new Scanner(System.in);
        numero=Ingreso.nextInt();
        residuo=numero%2;
        
        if(residuo==0){
            System.out.println("El numero par");
        }else{
            System.out.println("El numero impar");
        }
    }
}
