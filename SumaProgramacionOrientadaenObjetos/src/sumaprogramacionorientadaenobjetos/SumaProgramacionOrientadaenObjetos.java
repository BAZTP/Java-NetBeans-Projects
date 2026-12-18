/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sumaprogramacionorientadaenobjetos;

import java.util.Scanner;

/**
 *
 * @author Bryan Zambrano
 */
public class SumaProgramacionOrientadaenObjetos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        //Clase 1 
        
        System.out.println("Hello World!");
        int n1=0;
        int n2=0;
        int n3=0;
        int n4=0;
        int total=0;
        Scanner reader=new Scanner(System.in);
        System.out.println("Ingrese numero 1");
        n1=reader.nextInt();
        System.out.println("Ingrese numero 2");
        n2=reader.nextInt();
        System.out.println("Ingrese numero 3"); 
        n3=reader.nextInt();
        System.out.println("Ingrese numero 4"); 
        n4=reader.nextInt();
       total=n1+n2+n3+n4;
       System.out.println(n1+"+"+n2+"+"+n3+"+"+n4+"="+total);
    }
    
}
