/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package matricula;

/**
 *
 * @author Bryan Zambrano
 */
abstract class Profesor {
    private String nombre;
     int codigoP=0;
    int cedula=0;
     void Profesor(String nombre, int cedula, int codigoP) {
        this.nombre = nombre;
        this.codigoP = codigoP;
        this.cedula = cedula;

    }
     public String getNombre(String nombre) {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
     public int getCedula(int cedula) {
        return cedula;
    }
      public void setCedula() {
        this.cedula = cedula;
    }

    public int getCodigoP(int codigoP) {
        return codigoP;
    }
    public void setCodigoP(int codigoP) {
        this.codigoP = codigoP;
    }
     public void ingresarDatos () {
        System.out.println("Ingrese el nombre del profesor 1: "+this.nombre);
        System.out.println("Ingresar la cedula:"+this.cedula);
         System.out.println("Ingresar codigoP:"+this.codigoP);

    }

    

    

}
