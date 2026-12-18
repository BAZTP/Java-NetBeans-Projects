/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vehiculoherencia;

/**
 *
 * @author Bryan Zambrano
 */
public class Furgoneta extends Vehiculo {
    private int carga;
    private int volumen;
    public Furgoneta(String matricula,String marca,String modelo,String color,double tarifa,int carga,int volumen){
      super(matricula,marca,modelo,color,tarifa);
        this.carga=carga;
        this.volumen=volumen;
    }
    public int getCarga(){
        return this.carga;
        
    }
    public int getVolumen(){
        return this.volumen;
        
    }
    public String getAtributos(){
        return super.getAtributos()+"  Carga(kg) :" +this.carga+"  Volumen(m3:)"+this.volumen;
    }
    
}
