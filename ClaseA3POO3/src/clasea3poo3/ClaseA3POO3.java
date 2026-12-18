/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package clasea3poo3;

/**
 *
 * @author Bryan Zambrano
 */
public class ClaseA3POO3 {

   int a=10; 
    static int b=5;
   public void metodo() {
      final int x=0;
       class B{
          void otroMetodo(){
              System.out.println(a); 
              System.out.println(b);
              System.out.println(x);
            }
        }  
       B in=new B();
       in.otroMetodo();
    }
   
  public static void main(String[] args) {
       new ClaseA3POO3().metodo();
  }
}
