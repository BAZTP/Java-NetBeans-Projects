/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package herenciadeber;

/**
 *
 * @author Bryan Zambrano
 */
public class Estudiantes extends Persona {
    private double sueldo=0.0;
    private String telefono;
    public Estudiantes(String nombre,int edad,String carrera,String direccion,double sueldo,String telefono){
       super(nombre,edad,carrera,direccion);
       this.sueldo=sueldo;
       this.telefono=telefono;
    }
    public double getSueldo(){
        return this.sueldo;
    }
   String getTelefono(){
       return this.telefono;
   }
   public String getAtributos(){
     return super.getAtributos()+ "  Sueldo: "+this.sueldo+" Telefono:"+this.telefono;
     
   }
    
}
