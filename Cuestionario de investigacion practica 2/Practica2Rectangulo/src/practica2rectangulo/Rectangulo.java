/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practica2rectangulo;

/**
 *
 * @author Danny
 */
public class Rectangulo {
    private float ladoMenor;
    private float ladoMayor;
    public Rectangulo(){
        this.ladoMenor=0;
        this.ladoMayor=0;
    }
    public void Rectngulo(float ladoMenor, float ladoMayor){
        this.ladoMenor=ladoMenor;
        this.ladoMayor=ladoMayor;
    }
    public float getladoMayor(){
        return this.ladoMayor;
    }
    public float getladoMenor(){
        return this.ladoMenor;
    }
    public void setladoMayor(float ladoMayor){
        this.ladoMayor=ladoMayor;
    }
    public void setladoMenor(float ladoMenor){
        this.ladoMenor=ladoMenor;
    }
    public float perimetro(float ladoMenor, float ladoMayor){
        float p=2*ladoMenor+2*ladoMayor;
        return p;
    }
    public float area(float ladoMenor, float ladoMayor){
        float a=ladoMenor*ladoMayor;
        return a;
    }
    
    
}
