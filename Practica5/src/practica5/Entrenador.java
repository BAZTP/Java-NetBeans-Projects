/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practica5;

/**
 *
 * @author alumnos
 */
public class Entrenador extends SeleccionFutbol {
    public Integer idFederacion;
    public Entrenador(String nombre, String apellidos){
        this.nombre=nombre;
        this.apellidos=apellidos;
    }
    public void planificarEntrenamiento(){
        System.out.print("Planificar Entrenamiento");
    }
    @Override
    public void entrenamiento(){
        System.out.print("Dirige un entrenamiento (Clase Entrenador)");
    }
    @Override
    public void partidoFutbol(){
        System.out.print("Dirige un Partido (Clase Entrenador)");
    }
}
