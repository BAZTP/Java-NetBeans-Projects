/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vector;
/**
 *
 * @author alumnos
 */
public class algoritmosOrdenamiento {
    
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
    public void quick (int[]v,int inicio,int fin){
        v=new int[v.length];
        int aux;
        //int inicio=a;
        //int fin=b;
        int privot=v.length/2;
        do{
            while(v[inicio]<privot){
            inicio++;
            }  
            while(v[inicio]<privot){
            fin--;
            } 
            if (inicio<fin){
                aux=v[inicio];
                v[inicio]=v[fin];
                 v[fin]=aux;
                 inicio++;
                 fin--;
            } 
        }while(inicio<fin);
    }
            
    public int factorial(int n){
        if(n==0){
            
            return 1;
        }else{
            return n*factorial(n-1);
            
        } 
    }       
    public int fibonacci(int n){
        if(n==0) {
            return 0;
           
        }else if(n==1){
            return 1;
        }else{
        return fibonacci(n-1)+fibonacci(n-2);
       }
    } 
    //Calcular la potencia de un numero,utilizando recursividad
    
    public int potencia (int base,int exponente){
        if(exponente==0){
            return base;
        }else{
            return base*potencia(base,exponente-1);
        }
        
    }
    //Encontrar el elemento mayor de un vector con recursividad
    public int mayor(int []v,int mayor,int n ){
        if(n==0){
            return mayor;
        }else if(v[n]>mayor){
            mayor=v[n];
            return mayor(v,n-1,mayor);
        }else{
            return mayor (v,n-1,mayor);    
        }   
    }
    //pasar el vector el indice y el numero mayor actual
     public int menor (int []v,int menor,int n ){
        if(n==0){
            return menor;
        }else if(v[n]<menor){
            menor=v[n];
            return mayor(v,n-1,menor);
        }else{
            return mayor (v,n-1,menor);    
        }   
    }

    //La suma de los elementos de un vector,Utilizando recursividad
     public int SumaVector (int[]v, int n ){
      if(n==0){
          return v[n];
      } else
      {
          return v[n]+SumaVector(v,n-1);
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
