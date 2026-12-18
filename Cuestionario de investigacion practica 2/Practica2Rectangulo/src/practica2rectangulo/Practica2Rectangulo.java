/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practica2rectangulo;
import java.util.Scanner;
/**
 *
 * @author Danny
 */
public class Practica2Rectangulo {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Rectangulo r=new Rectangulo();
        Scanner scan=new Scanner(System.in);
        
        System.out.println("Ingrese el lado Mayor");
        r.setladoMayor(scan.nextInt());
        
        System.out.println("Ingrese el lado Menor");
        r.setladoMenor(scan.nextInt());
        
        System.out.println("Lado mayor: "+r.getladoMayor());
        System.out.println("Lado menor: "+r.getladoMenor());
        
        float pr=r.perimetro(r.getladoMenor(),r.getladoMayor());
        float ar=r.area(r.getladoMenor(),r.getladoMayor());
        
        System.out.println("El  es: "+ pr);
        System.out.println("El area es: "+ ar);
        
    }
    
}
