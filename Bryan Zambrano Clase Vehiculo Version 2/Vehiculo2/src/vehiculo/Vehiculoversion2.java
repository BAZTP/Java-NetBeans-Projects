/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package vehiculo;

/**
 *
 * @author Bryan Zambrano
 */
public class Vehiculoversion2 {
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
      VehiculoP2 vehiculo1=new VehiculoP2("PCR","Chevrolet","CAPTIVA","ROJO",25000);
      VehiculoP2 vehiculo2=new VehiculoP2("PCR","BMW","Serie 4 Cabri","ROJO",80000);
      VehiculoP2 vehiculo3=new VehiculoP2("PCR","TOYOTA","FORTUNER 202","ROJO",60000);
      VehiculoP2 vehiculo4=new VehiculoP2("PCR","RENAULT","TRAKER","ROJO",15000);
      VehiculoP2 vehiculo5=new VehiculoP2("PCR","KIA","SPORTAGE","ROJO",35000);
    
       vehiculo1.setDisponible(true);
       vehiculo2.setDisponible(false);
       vehiculo3.setDisponible(true);
       vehiculo4.setDisponible(false);
       vehiculo5.setDisponible(true);
        
        System.out.println("Vehiculo 1:");
        vehiculo1.mostrar();
        System.out.println("\n Vehiculo 2:");
        vehiculo2.mostrar();
        System.out.println("\n Vehiculo 3:");
        vehiculo3.mostrar();
        System.out.println("\n Vehiculo 4:");
        vehiculo4.mostrar();
        System.out.println("\n Vehiculo 5:");
        vehiculo5.mostrar();
    }
        
    }
    

