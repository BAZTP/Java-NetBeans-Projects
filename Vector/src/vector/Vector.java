/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package vector;
import java.io.*;
/**
 *
 * @author alumnos
 */
public class Vector {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int vector[]=new int[4];
        vector[1]=99;
        vector[3]=33;
        vector[0]=23;
        vector[2]=10;
        System.out.println("El valor en la posicion 3 del arreglo es:"+vector[3]);
        System.out.println("La longitud de vector es:"+vector.length);
    }
    
}
