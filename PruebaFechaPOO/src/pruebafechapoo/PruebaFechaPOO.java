/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pruebafechapoo;

/**
 *
 * @author Bryan Zambrano
 */
public class PruebaFechaPOO {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Fecha f=new Fecha();
        
        f.setDia(31);
        f.setMes(11);
        f.setAnio(2022);
       
        System.out.println("Dia="+f.getDia());
        System.out.println("Dia="+f.getMes());
        System.out.println("Dia="+f.getAnio());

        System.out.println(f);

    }
    
}
