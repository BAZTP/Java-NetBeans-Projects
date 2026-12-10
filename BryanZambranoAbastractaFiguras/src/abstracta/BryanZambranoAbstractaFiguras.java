/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package abstracta;

/**
 *
 * @author Bryan Zambrano
 */
public class BryanZambranoAbstractaFiguras {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        System.out.println("Figuras Geometricas:");

        Rectangulo r=new Rectangulo();
        r.area(4, 3);
        System.out.println("Rectangulo:");
        System.out.println("Area:"+r.getArea()+" cm");
        System.out.println("Perimetro:"+r.getPerimetro()+" cm");
        
        System.out.println("");
        Triangulo t=new Triangulo();
        t.area(4, 3);
        t.perimetrotriangulo(4, 3,12);
        System.out.println("Triangulo:");
        System.out.println("Area:"+t.getArea()+" cm");
        System.out.println("Perimetro:"+t.getPerimetro()+" cm");
     
        System.out.println("");
        Cuadrado c=new Cuadrado();
        c.area(12, 12);
        c.perimetrocuadrado(12);
        System.out.println("Cuadrado:");
        System.out.println("Area:"+c.getArea()+" cm");
        System.out.println("Perimetro:"+c.getPerimetro()+" cm");
        
        System.out.println("");
        Cubo a=new Cubo();
        a.areac(12);
        c.perimetrocubo(12);
        System.out.println("Cubo:");
        System.out.println("Area:"+a.getArea()+" cm");
        System.out.println("Perimetro:"+a.getPerimetro()+" cm");
//        
    }
    
}
