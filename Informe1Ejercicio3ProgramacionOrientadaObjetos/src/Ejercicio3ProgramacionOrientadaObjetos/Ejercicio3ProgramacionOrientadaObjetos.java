/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Ejercicio3ProgramacionOrientadaObjetos;
import java.util.*;
/**
 *
 * @author Bryan Zambrano
 */
public class Ejercicio3ProgramacionOrientadaObjetos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
         Scanner Ingreso=new Scanner(System.in);
         Metodos In=new Metodos();
         int notas;
         System.out.println("Ingrese la cantidad de notas a promediar");
         notas=Ingreso.nextInt();
         System.out.println("For");
         In.cajaTextoForMetodo1(notas);
         System.out.println("DoWhile");
         In.cajaTextoDoWhileMetodo2(notas);       
         System.out.println("While");
         In.cajaTextoWhileMetodo3(notas);
    }
   
}
