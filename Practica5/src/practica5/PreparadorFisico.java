/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practica5;

/**
 *
 * @author alumnos
 */
public class PreparadorFisico extends SeleccionFutbol {
    public PreparadorFisico(String nombre, String apellidos){
        this.nombre=nombre;
        this.apellidos=apellidos;
    }
    public String experienciaOtrosEquipos;
    public Integer CodigoProfesional;
    public void planPreparacion(){
        System.out.print("Preparacion");
    }
    @Override
    public void entrenamiento(){
        System.out.print("Apoya al entrenador en el entrenamiento (Clase PreparadorFisico)");
    }
}
