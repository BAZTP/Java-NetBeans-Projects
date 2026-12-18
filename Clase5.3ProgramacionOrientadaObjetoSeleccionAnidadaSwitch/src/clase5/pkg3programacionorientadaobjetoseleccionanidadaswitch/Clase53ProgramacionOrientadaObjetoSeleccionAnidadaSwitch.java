/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package clase5.pkg3programacionorientadaobjetoseleccionanidadaswitch;
import java.util.*;
/**
 *
 * @author Bryan Zambrano
 */
public class Clase53ProgramacionOrientadaObjetoSeleccionAnidadaSwitch {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
          System.out.println("Ingrese la estacion 1=Primavera,2=Verano,3=Otoño,4=Invierno");
        Scanner Ingreso=new Scanner(System.in);
        int est =Ingreso.nextInt();
        switch(est){
            case 1:System.out.println("Es Primavera");
            break;
            case 2:System.out.println("Es Verano");
            break;
            case 3:System.out.println("Es Otoño");
            break;
            case 4:System.out.println("Es Invierno");
            break;
            default:System.out.println("NO es estacion");
            break;
        }
    }
    
}
