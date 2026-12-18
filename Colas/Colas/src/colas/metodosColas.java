/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package colas;

/**
 *
 * @author BryanZambrano
 */
public class metodosColas {
    //Paises
    class Nodo{
        String dato;
       
        Nodo sig;    
    }
    
    private Nodo raiz, ultimo;
    
    public metodosColas(){
        raiz=null;
        ultimo=null;
     
    }
    
    public boolean vacia(){
        if(raiz!=null){
            return false;
        }else{
            return true;
        }  
    }
    
    public void encolar(String x){
        Nodo nuevo;
        nuevo=new Nodo();
        nuevo.dato=x;
       
      
        nuevo.sig=null;
        
        if(vacia()){
            raiz=nuevo;
            ultimo=nuevo;
        }else{
            ultimo.sig=nuevo;
            ultimo=nuevo;  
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
    
    public void imprimir(){
        if(!vacia()){
            Nodo recorrido=raiz;
            while(recorrido!=null){
                System.out.print(recorrido.dato+"->" );
                recorrido=recorrido.sig;
            }
            System.out.println();
        }else{
            System.out.println("La cola esta vacia");
        }
    }
    
    //Poblacion 
    
    
}









