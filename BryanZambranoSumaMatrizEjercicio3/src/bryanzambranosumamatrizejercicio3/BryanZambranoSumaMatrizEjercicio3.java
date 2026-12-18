/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bryanzambranosumamatrizejercicio3;
import java.util.*;
/**
 *
 * @author Bryan Zambrano
 */
public class BryanZambranoSumaMatrizEjercicio3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int FilaA, ColumnaA;
       int conteopares=0,conteoimpares=0; 
    Scanner Ingresar = new Scanner(System.in);
    System.out.print("Ingresar Numero de la fila: ");
    FilaA = Ingresar.nextInt();
    System.out.print("Ingresar Numero de columna: ");
    ColumnaA = Ingresar.nextInt();
    int a[][] = new int[FilaA][ColumnaA];
    System.out.println("Matriz A : ");
    for (int i = 0; i < FilaA; i++) {
        for (int j = 0; j < ColumnaA; j++){ 
           a[i][j] = Ingresar.nextInt();
        }
    }
    System.out.println("\nMatriz");
    for (int i = 0; i < FilaA; i++) {
        for (int j = 0; j < ColumnaA; j++){ 
            System.out.print(a[i][j]+" ");
        }
        System.out.println();
    }
    for (int i = 0; i < FilaA; i++) {
        for (int j = 0; j < ColumnaA; j++){ 
           if(a[i][j]%2==0){
                conteopares++; 
           }else{
               conteoimpares++;
           }   
        }
    }
        System.out.println("Hay en total "+conteopares+" pares y "+conteoimpares+" impares");

    
      int par[]=new int[conteopares];
        int impar[]=new int[conteoimpares];
        conteopares=0;
        conteoimpares=0;
        for(int i=0;i<ColumnaA;i++){
          
            if(a[i][i]%2==0){
                par[conteopares]=a[i][i];
                conteopares++;
            }else{
                impar[conteoimpares]=a[i][i];
                conteoimpares++;
            }
        }
        
        System.out.println("Impares");
        for(int i=0;i<conteoimpares;i++){
            System.out.println(impar[i]);
        }
        System.out.println("Pares");
        for(int i=0;i<conteopares;i++){
            System.out.println(par[i]);
        }   
    }
    
}
