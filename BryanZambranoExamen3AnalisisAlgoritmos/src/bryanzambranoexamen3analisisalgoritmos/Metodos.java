/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bryanzambranoexamen3analisisalgoritmos;

/**
 *
 * @author Bryan Zambrano
 */
public class Metodos {
    class Nodo{
        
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
   public void encolar(String x){
       Nodo nuevo;
       nuevo=new Nodo();
       nuevo.est=x;
       
     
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
                System.out.print(recorrido.est+"-->");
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

  
    
}

