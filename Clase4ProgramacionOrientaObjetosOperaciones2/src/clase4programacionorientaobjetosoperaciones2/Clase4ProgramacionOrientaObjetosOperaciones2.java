/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package clase4programacionorientaobjetosoperaciones2;
import java.util.Scanner;
/**
 *
 * @author Bryan Zambrano
 */
public class Clase4ProgramacionOrientaObjetosOperaciones2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc=new Scanner(System.in);
        int numero1,numero2,resultado1,resultado2;
        System.out.println("Introduca el primer numero");
        numero1=sc.nextInt();
         System.out.println("Introduca el segundo numero");
        numero2=sc.nextInt();
        resultado1=sumar(numero1,numero2);
        resultado2=multiplicar(numero1,numero2);
        System.out.println("Suma:"+resultado1);
         System.out.println("Multiplacion:"+resultado2);
        
    }
    public static int sumar(int a,int b)
    {
        int c;
        c=a+b;
        return c;
       
    }
    public static int multiplicar(int a,int b)
      {
          
       int c;
        c=a*b;
        return c;   
      }      
}
