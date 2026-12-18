/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package formatofecha;

/**
 *
 * @author alumnos
 */
public class CambioFormatoFecha extends Fecha{
    private static String meses[]={"Enero","Febrero","Marzo","Abril","Mayo","Junio","Julio","Agosto"
        ,"Septiembre","Octubre","Noviembre","Diciembre"
    };
    public CambioFormatoFecha(int d1,int m1,int a1){
        super(d1,m1,a1);
    }
    public String toString(){
        return getDia()+" de "+meses[getMes()-1]+" de "+getAnio();
    }
}
