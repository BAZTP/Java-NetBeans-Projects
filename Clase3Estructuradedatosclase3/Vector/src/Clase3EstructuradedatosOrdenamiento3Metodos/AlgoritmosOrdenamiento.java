/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clase3EstructuradedatosOrdenamiento3Metodos;

/**
 *
 * @author alumnos
 */
public class AlgoritmosOrdenamiento {
    
    public void burbuja(int[] v){
        for(int i=0;i<v.length;i++){
            for(int j=0; j<v.length-i-1;j++){
                if(v[j]>v[j+1]){
                    int aux;
                    aux=v[j];
                    v[j]=v[j+1];
                    v[j+1]=aux;
                }
            }
        }
    }
    
    public void insercion(int[] v){
        for(int i=0;i<v.length;i++){
            int aux=v[i];
            int j;
            for(j=i-1;j>=0 && v[j]>aux;j--){
                v[j+1]=v[j];
            }
            v[j+1]=aux;
        }
    }
    
    public void ordenarString(String[] paises){
        for(int i=0;i<paises.length;i++){
            for(int j=0; j<paises.length-i-1;j++){
                if(paises[j].compareTo(paises[j+1])>0){
                    String aux;
                    aux=paises[j];
                    paises[j]=paises[j+1];
                    paises[j+1]=aux;
                }
            }
        }
    }
    
    public void mostrar(int[] v){
        for(int i=0;i<v.length;i++){
            System.out.println(v[i]);
        }
    
    }
    
    public void mostrarString(String[] paises){
        for(int i=0;i<paises.length;i++){
            System.out.println(paises[i]);
        }
    
    }
}
