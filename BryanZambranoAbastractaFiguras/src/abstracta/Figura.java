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
    protected int L1;
    protected int L2;
    protected int L3;
void area (int x, int y){
        L1=x;
        L2=y;   
    }
void areac (int x){
        L1=x;
    }
 void perimetro (int x, int y,int z){
        L1=x;
        L2=y;
        L3=z;
    }
  void perimetrotriangulo (int x, int y,int z){
        L1=x;
        L2=y;
        L3=z;
    }
  void perimetrocuadrado (int x){
        L1=x;
     
    }
  void perimetrocubo (int x){
        L1=x;
    }
    abstract float getArea();
    abstract float getPerimetro();
}
