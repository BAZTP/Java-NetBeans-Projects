/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package clase5.pkg1programacionorientadaobjetos;
import java.util.*;
/**
 *
 * @author Bryan Zambrano
 */
public class Clase51ProgramacionOrientadaObjetos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
         double sueldo;
        int as;
        double aumento;
        
        Scanner entrada=new Scanner(System.in);
        System.out.println("Ingrese el sueldo: ");
        sueldo=entrada.nextFloat();
        System.out.println("Ingrese la antiguedad: ");
        as=entrada.nextInt();
        if(sueldo<700 && as>5)
            aumento=sueldo*0.15;
        else
            aumento=sueldo*0.05;
        
        System.out.println("El nuevo sueldo es: "+aumento);
    }
    
}
