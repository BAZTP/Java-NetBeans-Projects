/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package deberbryanzambranoalgoritmosdeordenamiento;
/**
 *
 * @author Bryan Zambrano
 */
public class Ordenamiento {
    public void AlgoritmoQuick(int[] array){
            array=quicksort1(array);
    }
    public int[] quicksort1(int numeros[]){
        return quicksort2(numeros,0,numeros.length-1);
    }
    public int[] quicksort2(int numeros[], int izq, int der){
        if(izq>=der)
            return numeros;
        int i=izq,d=der;
        if(izq!=der){
            int pivote;
            int aux;
            pivote=izq;
            while (izq!=der){
                while (numeros[der]>=numeros[pivote] && izq<der)
                    der--;
                if(der!=izq){
                    aux=numeros[der];
                    numeros[der]=numeros[izq];
                    numeros[izq]=aux;
                }
            }
            if(izq==der){
                quicksort2(numeros,i,izq-1);
                quicksort2(numeros,izq+1,d);
            }
            }else{
               return numeros; 
            }
            return numeros;
        }
      public void mostrar(int[] v){
        for(int i=0;i<v.length;i++){
            System.out.println(v[i]);
        }
    
    }
    public void shell(int[] arreglo){
        int salto,i,j,k,auxiliar;
        salto=arreglo.length/2;
        while(salto>0){
            for(i=salto;i<arreglo.length;i++){
                j=i-salto;
                while(j>=0){
                    k=j+salto;
                    if(arreglo[j]<=arreglo[k]){
                        j=-1;
                    }else{
                        auxiliar=arreglo[j];
                        arreglo[j]=arreglo[k];
                        arreglo[k]=auxiliar;
                        j-=salto; 
                    }
                }
            }
            salto=salto/2;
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
 
 
}
   
     
   
    
    
   


