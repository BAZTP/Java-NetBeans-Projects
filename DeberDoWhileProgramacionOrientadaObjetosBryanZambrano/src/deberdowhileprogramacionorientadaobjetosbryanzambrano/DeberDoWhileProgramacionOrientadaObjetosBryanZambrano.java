/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package deberdowhileprogramacionorientadaobjetosbryanzambrano;
import java.util.Scanner;
/**
 *
 * @author Bryan Zambrano
 */
public class DeberDoWhileProgramacionOrientadaObjetosBryanZambrano {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc=new Scanner (System.in);
        String cadena;
        System.out.println("Introduca una cadena de texto");
        cadena=sc.nextLine();
        System.out.println("For");
        cajaTextoForMetodo1(cadena);
        System.out.println("Deber Metodos");
        System.out.println("Do - while");
        cajaTextoDoWhileMetodo2(cadena);
        System.out.println("While");
        cajaTextoWhileMetodo3(cadena);
    }
    public static void cajaTextoForMetodo1(String str){
        int n=str.length();
        System.out.println("La longitud es:"+n);
        for(int i=0;i<n+4;i++){
          System.out.print("#");
        }
       System.out.println();
       System.out.println("#"+str+"#");
       for(int i=0;i<n+4;i++){
           System.out.print("#");
       }
        System.out.println("");
    }
     
    public static void cajaTextoDoWhileMetodo2(String str){
        int n = str.length();
        int i = 0;
        do{
            System.out.print("#");
            i++;
        }while(i<n+4);
        System.out.println();
        System.out.println("#"+str+"#");
        i=0;
        do{
            System.out.print("#");
            i++;
        }while(i<n+4);
        System.out.println();
    }
    public static void cajaTextoWhileMetodo3(String str){
        int n = str.length();
        int i = 0;
        while(i < n+4){
            System.out.print("#");
            i++;
        }
        System.out.println();
        System.out.println("#"+str+"#");
        i=0;
        while(i < n+4){
            System.out.print("#");
            i++;
        }
        System.out.println();
    }
}
    
