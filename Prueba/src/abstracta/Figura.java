/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package abstracta;

/**
 *
 * @author Bryan Zambrano
 */
   abstract class Figura {
    protected int ancho;
    protected int alto;
    void setDatos (int x, int y){
        ancho=x;
        alto=y;
    }
    void mostrarDatos(){
        System.out.println("ancho="+ancho);
        System.out.println("alto="+alto);
    }
    abstract float getArea();
}
