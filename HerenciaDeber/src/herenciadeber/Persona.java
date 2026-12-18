/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package herenciadeber;

/**
 *
 * @author Bryan Zambrano
 */
public class Persona {
    private String nombre;
    private String carrera;
    private String direccion;
    int edad;
    public Persona(String nombre,int edad,String carrera,String direccion){
        this.nombre=nombre;
        this.edad=edad;
        this.carrera=carrera;
        this.direccion=direccion;
    }
    String getAtributos(){
       return" Nombre: "+this.nombre+" Edad: "+this.edad+" Carrera: "+this.carrera+" Direccion: "+this.direccion; 
       
    }
   
    
}
