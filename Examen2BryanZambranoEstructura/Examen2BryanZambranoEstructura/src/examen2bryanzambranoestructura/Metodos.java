/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package examen2bryanzambranoestructura;

/**
 *
 * @author Bryan Zambrano
 */
public class Metodos {
    class Nodo{
        int tam;
        String est;
        String doc;
        Nodo sig;
    }
    private Nodo raiz,ultimo;
    
   public Metodos(){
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
   public void encolar(String x, String z,int y){
       Nodo nuevo;
       nuevo=new Nodo();
       nuevo.est=x;
       nuevo.doc=z;
       nuevo.tam=y;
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
                System.out.print(recorrido.est+","+recorrido.doc+"Tamaño"+recorrido.tam+"KB"+"-->");
                recorrido=recorrido.sig;
            }
            System.out.println();
        }else {
            System.out.println("La cola esta vacia ");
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
public int pesoArchivo(){
      if(!vacia()){
         int tam =raiz.tam;
          if(raiz==ultimo){
              raiz=null;
              ultimo=null;
          }else{
              raiz=raiz.sig;
          }
          return tam;
      }else {
          return Integer.MAX_VALUE;
      }
       
     
      
  }
  public void imprimirArchivo(){
      if(!vacia()){
          System.out.println("El archivo: "+raiz.doc+" tiene la mayor tamaño con: "+raiz.tam+"KB");
      }
  }
    
}
