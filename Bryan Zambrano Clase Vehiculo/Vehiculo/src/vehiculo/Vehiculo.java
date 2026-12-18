/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package vehiculo;

/**
 *
 * @author Bryan Zambrano
 */
public class Vehiculo {
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
      VehiculoP vehiculo1=new VehiculoP("PCR","Chevrolet","CAPTIVA","ROJO",25000);
      VehiculoP vehiculo2=new VehiculoP("PCR","BMW","Serie 4 Cabri","AZUL",80000);
      VehiculoP vehiculo3=new VehiculoP("PCR","TOYOTA","FORTUNER 2022","BLANCO",60000);
      VehiculoP vehiculo4=new VehiculoP("PCR","RENAULT","TRAKER","PLOMO",15000);
      VehiculoP vehiculo5=new VehiculoP("PCR","KIA","SPORTAGE","DORADO",35000);
       vehiculo1.setDisponible(true);
       vehiculo2.setDisponible(true);
       vehiculo3.setDisponible(true);
       vehiculo4.setDisponible(false);
       vehiculo5.setDisponible(false);
        
        System.out.println("Vehiculo 1:");
        System.out.println("Matricula:"+vehiculo1.Matricula);
        System.out.println("Marca y modelo:"+vehiculo1.Marca+"  - "+vehiculo1.Modelo);
        System.out.println("Color:"+vehiculo1.Color);
        System.out.println("Tarrifa:"+vehiculo1.Tarifa);
        vehiculo1.mostrar();
        System.out.println("---------------");
        
        
        System.out.println(" Vehiculo 2:");
        System.out.println("Matricula:"+vehiculo2.Matricula);
        System.out.println("Marca y modelo:"+vehiculo2.Marca+"  - "+vehiculo2.Modelo);
        System.out.println("Color:"+vehiculo2.Color);
        System.out.println("Tarrifa:"+vehiculo2.Tarifa);
        vehiculo2.mostrar();
        System.out.println("---------------");
          
          
        System.out.println(" Vehiculo 3:");
        System.out.println("Matricula:"+vehiculo3.Matricula);
        System.out.println("Marca y modelo:"+vehiculo3.Marca+"  - "+vehiculo3.Modelo);
        System.out.println("Color:"+vehiculo3.Color);
        System.out.println("Tarrifa:"+vehiculo3.Tarifa);
        vehiculo3.mostrar();
        System.out.println("---------------");
            
            
        System.out.println(" Vehiculo 4:");
        
        System.out.println("Matricula:"+vehiculo4.Matricula);
        System.out.println("Marca y modelo:"+vehiculo4.Marca+"  - "+vehiculo4.Modelo);
        System.out.println("Color:"+vehiculo4.Color);
        System.out.println("Tarrifa:"+vehiculo4.Tarifa);
        vehiculo4.mostrar();
        System.out.println("---------------");
         
         
        System.out.println(" Vehiculo 5:");
        System.out.println("Matricula:"+vehiculo5.Matricula);
        System.out.println("Marca y modelo:"+vehiculo5.Marca+"  - "+vehiculo5.Modelo);
        System.out.println("Color:"+vehiculo5.Color);
        System.out.println("Tarrifa:"+vehiculo5.Tarifa);
        vehiculo5.mostrar();
        System.out.println("---------------");
    }
        
    }
    

