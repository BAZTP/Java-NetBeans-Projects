/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package clase4programacionorientadaobjetosotroejercicio;
import java.util.Scanner;
/**
 *
 * @author Bryan Zambrano
 */
public class Clase4ProgramacionOrientadaObjetosOtroejercicio {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc=new Scanner(System.in);
        int year;
        System.out.println("Introduca el  año:");
        year=sc.nextInt();
        if(isLeapYear(year))
            System.out.println("Es Bisiesto");
        else
            System.out.println("No es Bisiesto");
         
    }
    public static boolean isLeapYear(int a){
        if(a%4==0  && a%100!=0 ||  a%400==0)
           return true;
        else
        
          return false;
        
        
    }
}
