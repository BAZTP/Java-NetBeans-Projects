/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pruebafechapoo2;

/**
 *
 * @author Bryan Zambrano
 */
public class PruebaFecha {
private int dia;
private int mes;
private int anio;
 public PruebaFecha(int dia, int mes, int anio){
   this.dia=dia;
   this.mes=mes;
   this.anio=anio;
 }
  public String toString(){
  return dia+"/"+mes+"/"+anio;
 }
}
