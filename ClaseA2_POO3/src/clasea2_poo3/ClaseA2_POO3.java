/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package clasea2_poo3;

/**
 *
 * @author Bryan Zambrano
 */
public class ClaseA2_POO3 {

   static int a=10;
// int a=10;
 static int b=5;
   static class B{
      B(){
          ClaseA2_POO3 s=new ClaseA2_POO3();
          System.out.println(a);
         // System.out.println(s.a);
          System.out.println(b);
      }
  }
    public static void main(String[] args) {
        // TODO code application logic here
        ClaseA2_POO3.B ab=new ClaseA2_POO3.B();
    }
    
    
}
