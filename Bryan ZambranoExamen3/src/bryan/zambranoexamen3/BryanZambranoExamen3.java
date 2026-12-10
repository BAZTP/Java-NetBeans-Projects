/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bryan.zambranoexamen3;

/**
 *
 * @author alumnos
 */
public class BryanZambranoExamen3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
       Item d=new Item() {};
       d.Item("Jurassic Park ", 60 , "False  ","Accion "," ");    
       
       d.PrintItem();
       CD c=new CD();
       c.CD("It", 120, "True", "Terror", "Steven Spielberg", 45);
       c.PrintCD();
       DVD v=new DVD();
       v.DVD("Mision Imposible", 60,"False", "Accion", "Brian De Palma");
  
       v.PrintDVD();
    }

}
