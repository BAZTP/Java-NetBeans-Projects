/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vehiculoherencia;
/**
 *
 * @author Bryan Zambrano
 */
public class Turismo extends Vehiculo{
    private int puertas;
    private boolean marchaAutomatica;
    public Turismo(String matricula,String marca,String modelo,String color,double tarifa,int puertas,boolean marchaAutomatica){
    super(matricula,marca,modelo,color,tarifa);
    this.puertas=puertas;
    this.marchaAutomatica=marchaAutomatica;
    }
    public int getPuertas(){
        return this.puertas;
    }
    public boolean getMarchaAutomatica(){
        return this.marchaAutomatica;
    }
    public String getAtributos(){
        return super.getAtributos()+" Puertas: "+this.puertas+" Marcha Automatica: "+this.marchaAutomatica;
    } 
   
}
