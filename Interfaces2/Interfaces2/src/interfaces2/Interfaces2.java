/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package interfaces2;

/**
 *
 * @author alumnos
 */
public class Interfaces2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Carro c=new Carro();
        Bicicleta b= new Bicicleta();
        c.avanzar();
        b.avanzar();
        c.detenerse();
        b.detenerse();
        b.sentarse();

    }
    
}
