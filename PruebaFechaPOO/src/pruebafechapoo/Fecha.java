/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pruebafechapoo;

/**
 *
 * @author Bryan Zambrano
 */
public class Fecha {
    private int dia;
    private int mes;
    private int anio;
  public void setDia(int dia){
    this.dia=dia;
 }
 public int getDia(){
    return dia;
 }
 public void setMes(int mes){
    this.mes=mes;
 }
 public int getMes(){
    return mes;
 }
 public void setAnio(int anio){
    this.anio=anio;
 }
 public int getAnio(){
    return anio;
 }
 public String toString(){
    return dia+"/"+mes+"/"+anio;
 }
}


