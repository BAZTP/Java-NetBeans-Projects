/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication4;
import java.util.*;
/**
 *
 * @author alumnos
 */
public class JavaApplication4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int n,serie=3;
        Scanner Entrada=new Scanner(System.in);
        System.out.println("Cuantos numeros de la serie desea:");
        n=Entrada.nextInt();
        for(int i=0;i<n;i++){
            System.out.println(serie+",");
            serie+=3;
        }
        System.out.println();
    }
    
}
