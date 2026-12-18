/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package formatofecha;

/**
 *
 * @author alumnos
 */
public class Fecha {
    private int dia;
    private int mes;
    private int anio;
    public Fecha(int d,int m,int a){
        dia=d;
        mes=m;
        anio=a;
    }
   public int getDia(){
       return dia;
   }
    public int getMes(){
       return mes;
   }
     public int getAnio(){
       return anio;
   }
     public void setDia(int dia){
         this.dia=dia;
     }
     public void setMes(int mes){
         this.mes=mes;
     }
     public void setAnio(int anio){
         this.anio=anio;
     }
     
        
}
