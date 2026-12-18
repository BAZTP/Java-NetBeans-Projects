/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practica5;

/**
 *
 * @author alumnos
 */
public abstract class SeleccionFutbol {
    public Integer id;
    public String nombre;
    public String apellidos;
    public Integer edad;
    public void viajar(){
        System.out.print("Viajar(Clase Padre)");
    }
    public void concentrarse(){
        System.out.print("Concentrarse(Clase Padre)");
    }
    public abstract void entrenamiento();
    public void partidoFutbol(){
        System.out.print("Asiste al Partido de Futbol (Clase Padre)");
    }
}
