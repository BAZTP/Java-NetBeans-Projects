/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package informe1ejercicio3estructuradatos;
import java.util.*;
/**
 *
 * @author Bryan Zambrano
 */
public class Informe1Ejercicio3EstructuraDatos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        //Dado N notas, calcular el promedio de las notas aprobadas y el promedio de las notas 
        //No aprobadas (Aprobados si nota mayor que 8) (hacerlo con DoWhile, While, For) 
        float acumulador=1;
        float notas=0;
       float promedio;
        System.out.println("Ingresar la cantidad de notas a promediar");
        Scanner Ingreso=new Scanner(System.in);
        float p=Ingreso.nextFloat();
        while(acumulador<=p){
            System.out.println("Ingrese la nota numero:"+acumulador);
            float n=Ingreso.nextFloat();
            notas +=n;
            acumulador++;
        }
        promedio=notas/p;
        System.out.println("El promedio es:"+promedio);  
        if(promedio>8){
            System.out.println("Aprobado");
        }else{
            System.out.println("No aprobado");
        }
    }

}


     
