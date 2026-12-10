/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package abstracta;

/**
 *
 * @author Bryan Zambrano
 */
public class Triangulo extends Figura {
    float getArea(){
        return((L1*L2)/2);
    }
     float getPerimetro(){
        return(L1+L2+L3);
    }
}


