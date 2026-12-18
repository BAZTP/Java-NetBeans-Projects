/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bryanzambranotareabucles;
import java.util.*;
/**
 *
 * @author Bryan Zambrano
 */
public class BryanZambranoTareaBucles {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner leer=new Scanner(System.in);
        
        int opc=1;
        do{
        do{
        System.out.println("1.Ejercicio 1");
        System.out.println("2.Ejercicio 2 ");
        System.out.println("3.Salir ");
        System.out.print("Escoga una opcion: ");
         System.out.println("");
        opc=leer.nextInt();
        }while(opc >=4||opc<=0);
        switch(opc){
            case 1:
               System.out.println("Ingrese 1");
                //Clasificar una lista de números indicando al final la cantidad de números pares y 
                //la cantidad de números impares. El dato a ingresar es un número y
                //se debe en el proceso repetir mientras el número ingresado sea diferente a cero
               int a[]={1,2,3,4,5};
              
               System.out.println("Numeros Impares:");  
              for(int i=0;i<a.length;i++){  
              if(a[i]%2!=0){  
              System.out.println(a[i]);  
             }  
             }  
             System.out.println("Numeros pares:");  
             for(int i=0;i<a.length;i++){  
             if(a[i]%2==0){  
             System.out.println(a[i]);  
             }  
             } 
            
                break;
            case 2:
                System.out.println("Ingrese 2");
                //Dado N notas, calcular el promedio de las notas 
              //aprobadas y el promedio de las notas desaprobadas (Aprobados si nota mayor que 8).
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
                break;
            default:
                System.out.println("");
                break;
        } 
       }while(opc!=3); 
    }
}
