/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio1tareaestructuradeseleccionprogramacionorientadaaobjetos;
import java.util.*;
/**
 *
 * @author Bryan Zambrano
 */
public class Ejercicio1TareaEstructuradeSeleccionProgramacionOrientadaaObjetos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        //Construya un programa en java que determine si un número es el mayor de tres números.
        System.out.println("Ingrese 3 numeros");
        Scanner Ingreso=new Scanner(System.in);
        int num1,num2,num3;
        num1=Ingreso.nextInt();
        num2=Ingreso.nextInt();
        num3=Ingreso.nextInt();
       if(num1>num2 & num3<num1){
            System.out.println("El numero mayor es :"+num1);
        }
       else{if(num2>num1 & num2>num3){
           System.out.println("El numero mayor es:"+num2);
       }else{
       System.out.println("El numero  mayor es:"+num3);   
       }          
    }
  }
}


