/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bryanzambranocorreccionpoo2;
import java.util.*;

/**
 *
 * @author Bryan Zambrano
 */
public class Metodos {
    private Scanner teclado;
    private int[][] mat;
    int n;
    int conteopares=0,conteoimpares=0;
    int par[]=new int[conteopares];
        int impar[]=new int[conteoimpares];
        
    public void Matriz() {
        teclado=new Scanner(System.in);
        System.out.print("Cuantas fila tiene la matriz:");
        int filas=teclado.nextInt();
        System.out.print("Cuantas columnas tiene la matriz:");
        int columnas=teclado.nextInt();
        mat=new int[filas][columnas];
        for(int i=0;i<mat.length;i++) {
            for(int j=0;j<mat[i].length;j++) {
                System.out.println("Digita un número para la posición: a["+i+"]["+j+"]");
                mat[i][j]=teclado.nextInt();
            }
        }
        System.out.println("\nMatriz");
    for (int i = 0; i < filas; i++) {
        for (int j = 0; j < columnas; j++){ 
            System.out.print(mat[i][j]+" ");
        }
        System.out.println();
    }
     
        for (int i=0;i<filas;i++){
            for(int j=0;j<columnas;j++){
                if(mat[i][j]%2==0){
                    conteopares++;
                    
                }else{
                    conteoimpares++;
                }
            }
        }
        System.out.println("Pares:"+conteopares);
        System.out.println("Impares:"+conteoimpares);
        
 }
    
    public void imprimir() {
    	int mayor=mat[0][0];
    	int filamay=0;
    	int columnamay=0;
          int sumatoria = 0;
        int cantidadDeElementos = 0;
        for(int i=0;i<mat.length;i++) {
            for(int j=0;j<mat[i].length;j++) {
                if (mat[i][j]>mayor) {
                    mayor=mat[i][j];
                    filamay=i;
                    columnamay=j;
                }
            }
        }
        System.out.println("Maximo:"+mayor);
        
        for (int[] mat1 : mat) {
            for (int y = 0; y < mat1.length; y++) {
                int numeroActual = mat1[y];
                sumatoria = sumatoria + numeroActual;
                cantidadDeElementos = cantidadDeElementos + 1;
            }
        } 
        System.out.println("Suma :"+sumatoria);   
        }
    }
    

    
 
     
     
    
  
      





