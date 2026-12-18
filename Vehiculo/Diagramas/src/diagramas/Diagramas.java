/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package diagramas;

/**
 *
 * @author alumnos
 */
public class Diagramas {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Auto o1=new Auto("Bryan.",2,4);
        Camioneta o2=new Camioneta("Bryan.",2,4);
        System.out.println("El dueño del auto es:"+o1.dueno);
        o1.caracteristicas();
        o2.caracteristicas();
        o2.carga(40);
       
      
    }
    
}
