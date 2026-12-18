/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vehiculoherencia;

/**
 *
 * @author Bryan Zambrano
 */
public class Vehiculo {
  private String matricula;
  private String marca;
  private String modelo;
  private String color;
  private double tarifa=0.0;
  private boolean disponible;
    public Vehiculo(String matricula,String marca,String modelo,String color,double tarifa){
         this.marca=marca;
        this.matricula=matricula;
        this.modelo=modelo;
        this.color=color;
        this.tarifa=tarifa;
        this.disponible=false; 
    
    }
    String getAtributos() {
        return"  Matricula: "+this.matricula+"Modelo:"+this.marca+""+this.modelo+" Color: "+this.color+" Tarifa: "+this.tarifa+" Disponible: "+this.disponible;
      
    }
}

