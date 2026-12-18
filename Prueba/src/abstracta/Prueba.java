/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package abstracta;

public class Prueba {

    
    public static void main(String[] args) {
        Rectangulo r=new Rectangulo();
        r.setDatos(4, 3);
        System.out.println("Calculo del area de un rectangulo:");
        r.mostrarDatos();
        System.out.println("Area:"+r.getArea());
        
        
        TrianguloRectangulo t=new TrianguloRectangulo();
        t.setDatos(4, 3);
        System.out.println("Calculo del area de un Triangulo Rectangulo:");
        t.mostrarDatos();
        System.out.println("Area:"+t.getArea());
    }
    
}
