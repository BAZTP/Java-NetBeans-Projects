/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package clase5.pkg2programacionorientadaobjeto;
import java.util.*;
/**
 *
 * @author Bryan Zambrano
 */
public class Clase52ProgramacionOrientadaObjeto {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        //seleccion doble
        double sueldo;
        Scanner entrada=new Scanner (System.in);
        System.out.print("Ingrese el sueldo:");
        sueldo=entrada.nextDouble();
        if(sueldo<1000)
            sueldo=sueldo*1.15;
        else
          sueldo=sueldo*1.10;
        
        System.out.println("El nuevo sueldo es:"+sueldo);
    }
    
}
