/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practica5;

/**
 *
 * @author alumnos
 */
public class Masajista extends SeleccionFutbol {
    public Masajista(String nombre, String apellidos){
        this.nombre=nombre;
        this.apellidos=apellidos;
    }
    public String titulacion;
    public Integer aniosExperiencia;
    public void darMasaje(){
        System.out.print("Da un masaje");
    }
    @Override
    public void entrenamiento(){
        System.out.print("Da asistencia en el entrenamiento (Clase Masajista)");
    }
    
}
