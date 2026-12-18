/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package herenciadeber;

/**
 *
 * @author Bryan Zambrano
 */
public class Extra extends Persona{
    private int horasextra;
    public Extra(String nombre,int edad,String carrera,String direccion,int horasextra){
    super(nombre,edad,carrera,direccion);
    this.horasextra=horasextra;
    }
    public int getHorasExtra(){
        return this.horasextra;
    }
    public String getAtributos(){
        return super.getAtributos()+" Horas extra:"+this.horasextra;
    }
 }