/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bryanzambranosumamatrizejercicio2;
import java.util.*;
/**
 *
 * @author Bryan Zambrano
 */
public class BryanZambranoSumaMatrizEjercicio2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int FilaA, ColumnaA;
        int FilaB, ColumnaB;
    Scanner Ingresar = new Scanner(System.in);
    System.out.println("Ingresar matriz A");
    System.out.print("Ingresar Numero de la fila: ");
    FilaA = Ingresar.nextInt();
    System.out.print("Ingresar Numero de columna: ");
    ColumnaA = Ingresar.nextInt();
    System.out.println("Ingresar matriz B");
    System.out.print("Ingresar Numero de la fila:  ");
    FilaB = Ingresar.nextInt();
    System.out.print("Ingresar Numero de columna: ");
    ColumnaB = Ingresar.nextInt();
    if (ColumnaA != FilaB) {
      System.out.println("No existe");
      return;
    }
    int a[][] = new int[FilaA][ColumnaA];
    int b[][] = new int[FilaB][ColumnaB];
    int[][] m = new int[FilaA][ColumnaB];
    System.out.println("Matriz A : ");
    for (int i = 0; i < FilaA; i++) {
      for (int j = 0; j < ColumnaA; j++) a[i][j] = Ingresar.nextInt();
    }
    System.out.println("Matriz B : ");
    for (int i = 0; i < FilaB; i++) {
      for (int j = 0; j < ColumnaB; j++) b[i][j] = Ingresar.nextInt();
    }
    
    System.out.println("");
      System.out.println("SUMA");
        for(int i=0;i<FilaA;i++){
            for(int j=0;j<ColumnaA;j++){
                m[i][j]=a[i][j]+b[i][j];                            
                System.out.print(m[i][j]+" ");
            }
        System.out.println("");
        }
    
    
    }
    
}
