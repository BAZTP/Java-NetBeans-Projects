/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bazt;

/**
 *
 * @author Bryan Zambrano
 */
public class exa {
     private int a;
    private int b;
    
     public static int Potencia(int base ,int exponente){
     if (exponente==0)
     {
        return 1;
     }else{
         return base*Potencia(base,exponente-1);
     }
    }
    public int Suma(int a, int b){
        return a+b;
    }
    public int geta(){
        return this.a;
    }
    public int getb(){
        return this.b;
    }
    public void seta(int a){
        this.a=a;
    }
    public void setb(int b){
        this.b=b;
    }
    
}
