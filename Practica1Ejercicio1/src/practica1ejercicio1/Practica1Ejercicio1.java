/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practica1ejercicio1;
import java.util.*;
/**
 *
 * @author alumnos
 */
public class Practica1Ejercicio1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        System.out.println("Ingrese la region 1=Sierra,2=Costa,3=Oriente,4=Insular");
        Scanner Ingreso=new Scanner(System.in);
        int est =Ingreso.nextInt();
        switch(est){
            case 1:System.out.println("Es Sierra");
            break;
            case 2:System.out.println("Es Costa");
            break;
            case 3:System.out.println("Es Oriente");
            break;
            case 4:System.out.println("Es Insular");
            break;
            default:System.out.println("No existe la región");
            break;
            
        }
    }
    }
    

