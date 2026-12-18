/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bryanzambranosumamatriz;
import java.util.*;
/**
 *
 * @author Bryan Zambrano
 */
public class BryanZambranoSumaMatriz {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner Integer=new Scanner(System.in);
        System.out.println("Digita las filas de las matries");
        int filas=Integer.nextInt();
        System.out.println("Digita las columnas de las matrices");
        int columnas=Integer.nextInt();
        int matrizA[][]=new int[filas][columnas];
        int matrizB[][]=new int[filas][columnas];
        int matrizRes[][]=new int[filas][columnas];
        //Escribir datos en la matrizA
        System.out.println("Datos de la Matriz A:");
        for(int i=0;i<filas;i++){
           for(int j=0;j<columnas;j++){
              System.out.println("Digita un número para la posición: a["+i+"]["+j+"] de la matriz A");
              matrizA[i][j]=Integer.nextInt();
           }
        }
        System.out.println("");
        //Escribir datos en la matrizB
        System.out.println("Datos de la Matriz B:");
        for(int i=0;i<filas;i++){
            for(int j=0;j<columnas;j++){
             System.out.println("Digita un número para la posición: a["+i+"]["+j+"] de la matriz B");
             matrizB[i][j]=Integer.nextInt();
            }
        }
        System.out.println("");
        System.out.println("Suma de las dos matrices:");
        for(int i=0;i<filas;i++){
            for(int j=0;j<columnas;j++){
                matrizRes[i][j]=matrizA[i][j]+matrizB[i][j];                            
                System.out.print(matrizRes[i][j]+" ");
            }
        System.out.println("");
        }
    }
    
}
