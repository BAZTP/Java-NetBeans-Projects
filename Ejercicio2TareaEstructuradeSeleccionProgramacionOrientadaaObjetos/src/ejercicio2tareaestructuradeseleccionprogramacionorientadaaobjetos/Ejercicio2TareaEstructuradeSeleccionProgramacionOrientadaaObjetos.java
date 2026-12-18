/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio2tareaestructuradeseleccionprogramacionorientadaaobjetos;
import java.util.*;
/**
 *
 * @author Bryan Zambrano
 */
public class Ejercicio2TareaEstructuradeSeleccionProgramacionOrientadaaObjetos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic her
        //Construya un programa en java tal que dado como dato dos variables de tipo entero,
        //obtenga el resultado de la siguiente función:
        System.out.println("Seleccione del 1= 100*v,2=100^v,3=100/v");
        Scanner Ingreso=new Scanner(System.in);
        int est =Ingreso.nextInt();
        int valor;
        int resultado;
        Scanner reader=new Scanner(System.in);
        switch(est){
            case 1:
             System.out.println("Ingrese un valor Entero");
             valor=reader.nextInt();
             resultado=valor*100;
             System.out.println("100 * "+valor+" = "+resultado);
            break; 
            case 2:
            System.out.println("Ingrese un valor Entero");
            valor=reader.nextInt();
            int acu=1;
            for(int i=1;i<=valor;i++)
                acu=acu*100;
             resultado=acu;
             System.out.println("100 ^"+valor+"="+resultado);
            break;
            case 3:
            System.out.println("Ingrese un valor Entero");
            valor=reader.nextInt();
             resultado=100/valor;
             System.out.println("100/"+valor+"="+resultado);
            break;
            default:System.out.println("0");
            break;
            
        }
  }     
}

    

