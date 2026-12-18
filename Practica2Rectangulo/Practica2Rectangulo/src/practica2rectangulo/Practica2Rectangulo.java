/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practica2rectangulo;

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
        r.setladoMayor(8);
        r.setladoMenor(5);
        
        System.out.println("Lado mayor: "+r.getladoMayor());
        System.out.println("Lado menor: "+r.getladoMenor());
        
        float pr=r.perimetro(5,8);
        float ar=r.area(5,8);
        
        System.out.println("El  es: "+ pr);
        System.out.println("El area es: "+ ar);
        
    }
    
}
