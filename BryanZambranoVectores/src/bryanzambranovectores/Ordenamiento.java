/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bryanzambranovectores;

/**
 *
 * @author Bryan Zambrano
 */
public class Ordenamiento {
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
       public void mostrar(int[] v){
        for(int i=0;i<v.length;i++){
            System.out.println(v[i]);
        }
    
    }
    public void burbuja2(int[] v){
        for(int i=0;i<v.length;i++){
            for(int j=0; j<v.length-1;j++){
                if(v[j]<v[j+1]){
                    int aux;
                    aux=v[j];
                    v[j]=v[j+1];
                    v[j+1]=aux;
                }
            }
        }
       
    }
    
}
