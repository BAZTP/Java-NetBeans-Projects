/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package colapaisesbryanzambrano;

/**
 *
 * @author Bryan Zambrano
 */
public class ColaPaisesBryanZambrano {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        metodosPaises mp= new metodosPaises();
       
        mp.vacia();
        mp.encolar("Ecuador", 10);
        mp.encolar("Mexico", 40);
        mp.encolar("Argentina", 60);
        mp.encolar("USA", 80);
         mp.encolar("USA", 90);
        mp.imprimir();
        
        
        mp.desencolar();
        mp.imprimir();
        mp.desencolar();
        mp.imprimir();
        mp.desencolar();
        mp.imprimir();
        mp.desencolar();
        mp.imprimir();
        
       
      
  
        mp.imprimirpoblacion();
      
    }
    
}
