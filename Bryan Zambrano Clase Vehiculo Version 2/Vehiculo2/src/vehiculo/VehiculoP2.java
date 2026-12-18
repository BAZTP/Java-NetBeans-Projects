/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vehiculo;

/**
 *
 * @author Bryan Zambrano
 */
public class VehiculoP2 {
   String Matricula;
   String Marca;
   String Modelo;
   String Color;
   double Tarifa;
   boolean Disponible;
  public VehiculoP2(String Matricula,String Marca,String Modelo,String Color,double Tarifa){
      this.Matricula=Matricula;
      this.Marca=Marca;
      this.Modelo=Modelo;
      this.Color=Color;
      this.Tarifa=Tarifa;
     
  }
    public String getMatricula(){
        return this.Matricula;
    }
    public String getMarca(){
        return this.Marca;
    }
    public String getModelo(){
        return this.Modelo;
    }
    public String getColor(){
        return this.Color;
    }
    public double getTarifa(){
        return this.Tarifa;
    }
    public boolean getDisponible(){
        return this.Disponible;          
    }
    public void setMatricula(String Matricula){
        this.Matricula=Matricula;
    }
    public void setMarca(String Marca){
        this.Marca=Marca;
    }
    public void setModelo(String Modelo){
        this.Modelo=Modelo;
    }
    
    public void setColor(String Color){
        this.Color=Color;
    }
    public void setTarifa(double Tarifa){
        this.Tarifa=Tarifa;
    }
    public void setDisponible(boolean Disponible){
        this.Disponible=Disponible;
     }
    
     public void mostrar(){
        System.out.println("Matricula: "+Matricula);
        System.out.println("Marca: "+Marca);
        System.out.println("Modelo: "+Modelo);
        System.out.println("Color: "+Color);
        System.out.println("Tarifa: "+Tarifa);
        if(Disponible){
            System.out.println("Disponibilidad: Hay disponibilidad");
        }else{
            System.out.println("Disponibilidad: No hay disponibilidad");
        }
        
    }
}
