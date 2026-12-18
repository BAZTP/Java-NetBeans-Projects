/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication3;
import java.util.*;
/**
 *
 * @author alumnos
 */
public class JavaApplication3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int cont=1;
        float totals=0,sueldo,prom;
        Scanner Entrada=new Scanner(System.in);
        while(cont<=10){
            System.out.println("Ingrese el sueldo del  trabajador:"+cont+":");
            sueldo=Entrada.nextFloat();
            totals+=sueldo;
            ++cont;
        }
        System.out.println("El total de sueldos es:"+totals);
        prom=totals/10;
        System.out.println("El promedio de sueldo es:"+prom);
    }
    
}
