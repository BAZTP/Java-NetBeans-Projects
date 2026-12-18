/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package claseapoo3;

/**
 *
 * @author Bryan Zambrano
 */
public class ClaseAPOO3 {

    /**
     * @param args the command line arguments
     */
    int a=10;
    ClaseAPOO3(){
        B ab=new B();
        ab.metodo();
    }
    class B{
        void metodo(){
            System.out.println(a);
        }
    }
    public static void main(String[] args) {
        // TODO code application logic here
        new ClaseAPOO3();
    }
    
}
