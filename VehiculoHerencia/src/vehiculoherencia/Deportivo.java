/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vehiculoherencia;

/**
 *
 * @author Bryan Zambrano
 */
public class Deportivo extends Vehiculo {
    private int cilindrada;
    public Deportivo(String matricula,String marca,String modelo,String color,double tarifa,int cilindrada){
       super(matricula,marca,modelo,color,tarifa);
        this.cilindrada=cilindrada;
    }
    public int getCilindrada(){
        return this.cilindrada;
    }
    public String getAtributos(){
        return super.getAtributos()+" Cilindrada(cm3):"+this.cilindrada;
    }
}
