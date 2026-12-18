/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package informeejercicio2estructuradatos;
import java.util.*;
/**
 *
 * @author Bryan Zambrano
 */
public class InformeEjercicio2EstructuraDatos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int numero;
        System.out.println("Ingrese un numero:");
       Scanner Ingreso=new Scanner(System.in);
        numero=Ingreso.nextInt();
        if(numero>0){
            System.out.println("Positivo");
        }  else { if(numero<0){
            System.out.println("Negativo");
        }else
            
                System.out.println("Nulo");
            
        }
    }
 }  

