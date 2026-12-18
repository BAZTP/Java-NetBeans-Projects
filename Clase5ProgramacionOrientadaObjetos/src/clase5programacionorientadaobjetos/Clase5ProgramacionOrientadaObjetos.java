/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package clase5programacionorientadaobjetos;
import java.util.*;
/**
 *
 * @author Bryan Zambrano
 */
public class Clase5ProgramacionOrientadaObjetos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
         int estacion;
        Scanner entrada=new Scanner(System.in);
        System.out.println("Ingrese por favor la estacion (1,2,3,4)");
        estacion=entrada.nextInt();
        if (estacion==1)
            System.out.println("La estacion primavera");
        else if(estacion==2)
            System.out.println("La estacion verano");
        else if(estacion==3)
            System.out.println("La estacion otoño");
        else if(estacion==4)
            System.out.println("La estacion invirtiendo");
        else 
            System.out.println("No existe estacion");
    }
    
}
