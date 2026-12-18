/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bryanzambranoexamenestructuradedatos;
/**
 *
 * @author Bryan Zambrano
 */
public class Metodos {
    public void sort(int[] A) {
      int n = A.length;
      for (int i = n / 2 - 1; i >= 0; i--) {
        heapify(A, n, i);
      }
      for (int i = n - 1; i >= 0; i--) {
        int temp = A[0];
        A[0] = A[i];
        A[i] = temp;
        heapify(A, i, 0);
      }
    }
    void heapify(int[] A, int n, int i) {
      int largest = i;
      int l = 2 * i + 1;
      int r = 2 * i + 2;
      if (l < n && A[l] > A[largest])
        largest = l;
      if (r < n && A[r] > A[largest])
        largest = r;
      if (largest != i) {
        int swap = A[i];
        A[i] = A[largest];
        A[largest] = swap;
        heapify(A, n, largest);
      }
    }
    public void mostrar(int[] v){
        for(int i=0;i<v.length;i++){
            System.out.println(v[i]);
        }
    } 
     public void AlgoritmoQuick(int[] A){
            A=quicksort1(A);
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
    }
  

    
   


    
