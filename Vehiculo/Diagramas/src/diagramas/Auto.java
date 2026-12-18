/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package diagramas;

/**
 *
 * @author alumnos
 */
public class Auto extends Vehiculo {
    private boolean descapotable;
    public Auto(String d,int p,int r){
        descapotable=false;
        this.dueno=d;
        this.ruedas=r;
        this.puertas=p;
    }
    public void subir(){
        System.out.println("Subir:");
    }
    public void bajar(){
        System.out.println("Bajar:");
    }
}
