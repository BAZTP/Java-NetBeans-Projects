/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package diagramas;

/**
 *
 * @author alumnos
 */
public class Camioneta extends Vehiculo{
    private float tara;
    private float carga;
     public Camioneta(String d,int p,int r){
        tara=0;
        carga=200;  
        this.dueno=d;
        this.ruedas=r;
        this.puertas=p;
     }
     @Override
      public void caracteristicas(){
     System.out.println("El auto tiene "+this.puertas+" puertas "+this.ruedas+" rueda "+this.carga+" k carga");
    }
     public void carga(float ki){
        this.carga=ki;
        System.out.println("Carga:"+this.carga);
    }
}
