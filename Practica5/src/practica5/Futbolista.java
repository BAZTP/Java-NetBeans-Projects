/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practica5;

/**
 *
 * @author alumnos
 */
public class Futbolista extends SeleccionFutbol {
    public Futbolista(String nombre, String apellidos){
        this.nombre=nombre;
        this.apellidos=apellidos;
    }
    public Integer dorsal;
    public String demarcacion;
    public void entrevista(){
        System.out.print("Da una Entrevista");
    }
    @Override
    public void entrenamiento(){
        System.out.print("Realiza un entrenamiento (Clase Futbolista)");
    }
    @Override
    public void partidoFutbol(){
        System.out.print("Juega un Partido (Clase Futbolista)");
    }
}
