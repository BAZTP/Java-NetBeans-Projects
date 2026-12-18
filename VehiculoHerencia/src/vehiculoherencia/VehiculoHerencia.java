/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package vehiculoherencia;

/**
 *
 * @author Bryan Zambrano
 */
public class VehiculoHerencia {
  
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
     Vehiculo miVehiculo=new Vehiculo("4050 ABJ  "," VW "," GTI "," Blanco ",100.0);
     Turismo  miTurismo=new Turismo("4060 TUR "," Skoda "," Fabia "," Blanco ", 90.0,2 ,false);
     Deportivo miDeportivo=new Deportivo("4070 DEP "," Ford "," Mustang "," Rojo ", 120.0, 2000);
     Furgoneta miFurgoneta=new Furgoneta("4080 FUR "," Fiat "," Ducato "," Azul ", 80.0 , 1200,8);
     
        System.out.println("Vehiculo: \n"+miVehiculo.getAtributos());
        System.out.println("Turimo:\n"+miTurismo.getAtributos());
        System.out.println("Deportivo:\n"+miDeportivo.getAtributos());
        System.out.println("Furgoneta:\n"+miFurgoneta.getAtributos());
        
      
                
    }
    
 }
     
   
    

