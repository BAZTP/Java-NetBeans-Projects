/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clase4poo3;

/**
 *
 * @author Bryan Zambrano
 */
public class Operaciones {
      private int numero1;
     private int numero2;
     public int getnumero1(){
           return this.numero1;
     }
      public int getnumero2(){
           return this.numero2;
     }
      public void setnumero1(int numero1){
          this.numero1=numero1;
      }
       public void setnumero2(int numero2){
          this.numero2=numero2;
      }
    public int suma(){
     return numero1+numero2;
   }
}
