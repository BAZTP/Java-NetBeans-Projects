/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package colapaisesbryanzambrano;

/**
 *
 * @author Bryan Zambrano
 */
public class metodosPaises {
     class Nodo{
        int poblacion;
        String Pais;
        Nodo sig;
    }
    private Nodo raiz,ultimo;
    
   public metodosPaises(){
       raiz=null;
       ultimo=null;
   }
   public boolean vacia(){
       if(raiz==null){ 
       return true;
       }else {
       return false;
        }
    }
   public void encolar(String x,int y){
       Nodo nuevo;
       nuevo=new Nodo();
       nuevo.Pais=x;
       nuevo.poblacion=y;
       nuevo.sig=null;
       if(vacia()){
           raiz=nuevo;
           ultimo=nuevo;
       }else{
           ultimo.sig=nuevo;
           ultimo=nuevo;
       }
   }
    public  void imprimir(){
        if(!vacia()){
            Nodo recorrido=raiz;
            while(recorrido!=null){
                System.out.print(recorrido.Pais+","+recorrido.poblacion+"-->");
                recorrido=recorrido.sig;
            }
            System.out.println();
        }else {
            System.out.println("la cola esta vacia ");
        }
    }
    public void desencolar(){
        if(!vacia()){
            if(raiz==ultimo){
                raiz=null;
                ultimo=null;
            }else{
                raiz=raiz.sig;
            }
        }
    }
  public int extraerPoblacion(){
      if(!vacia()){
         int poblacion =raiz.poblacion;
          if(raiz==ultimo){
              raiz=null;
              ultimo=null;
          }else{
              raiz=raiz.sig;
          }
          return poblacion;
      }else {
          return Integer.MAX_VALUE;
      }

  }
  public void imprimirpoblacion(){
      if(!vacia()){
          System.out.println("El pais "+raiz.Pais+" tiene la mayor poblacion con "+raiz.poblacion);
      }
  }
}
