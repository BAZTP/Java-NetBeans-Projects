/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package OperacionesEstructuradeDatos;
import java.util.Scanner;
/**
 *
 * @author alumnos
 */
public class Clase1EstructuradeDatosOperaciones {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        //System.out.println("Hola mundo,desde Java"); 
        Scanner entrada=new Scanner(System.in);
        Operaciones op=new Operaciones();
        int a,b;
        System.out.println("Ingrese el primer numero ");
        a=entrada.nextInt();
        System.out.println("Ingrese el segundo numero ");
        b=entrada.nextInt();
        op.suma(a, b);
        op.resta(a, b);
        op.multiplicacion(a, b);
        op.division(a, b);
    }
    
}
