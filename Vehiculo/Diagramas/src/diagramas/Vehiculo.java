/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package diagramas;

/**
 *
 * @author alumnos
 */
abstract class Vehiculo {
    public String dueno;
    public int puertas,ruedas;
    public void  Vehiculo(String d,int p,int r){
        this.dueno=d;
        this.ruedas=r;
        this.puertas=p;
    }
    public void caracteristicas(){
        System.out.println("El auto tiene "+this.puertas+" puertas y "+this.ruedas+" ruedas");
    }
            
}
