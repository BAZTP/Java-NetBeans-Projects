/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package colas;

/**
 *
 * @author BryanZambrano
 */
public class Colas {


    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        metodosColas mc=new metodosColas();
        metodosColas2 pc=new metodosColas2();
        
        System.out.println("Paises");
        mc.encolar("Panama");
        mc.encolar("Colombia");
        mc.encolar("Mexico");
        mc.encolar("Argentina");
        mc.encolar("USA");
        mc.imprimir();
        mc.desencolar();
        mc.imprimir();
        mc.desencolar();
        mc.imprimir();
        mc.desencolar();
        mc.imprimir();
        mc.desencolar();
        mc.imprimir();
        mc.desencolar();
        mc.imprimir();
        
        System.out.println("");
        
        System.out.println("Poblacion ");
        pc.encolar(54000);
        pc.encolar(2500);
        pc.encolar(2300);
        pc.encolar(1090);
        pc.encolar(560);
        pc.imprimir();
        pc.desencolar();
        pc.imprimir();
        pc.desencolar();
        pc.imprimir();
        pc.desencolar();
        pc.imprimir();
        pc.desencolar();
        pc.imprimir();
        pc.desencolar();
        pc.imprimir();
 
        System.out.println("");
        System.out.println("Mayor Poblacion");
        mc.encolar("Panama");
        mc.imprimir();
       
      
    }
     
    
}
