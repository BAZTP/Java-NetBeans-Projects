/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bryanzambranovector;
import java.util.*;
/**
 *
 * @author Bryan Zambrano
 */
public class BryanZambranoVector {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
    
        // TODO code application logic here
        Scanner entrada=new Scanner(System.in);
      int n;
      int conteopares=0,conteoimpares=0;
      System.out.println("Ingrese el tamaño del vector:");
      n=entrada.nextInt();
      int[] array=new int [n];
        for(var i=0;i<n;i++){
            System.out.println("Ingrese el numero:"+(i+1));
            array[i]=entrada.nextInt();
            
        if(array[i]%2==0){
           conteopares++; 
        }else{
            conteoimpares++;
        }
        }
        int par[]=new int[conteopares];
        int impar[]=new int[conteoimpares];
        conteopares=0;
        conteoimpares=0;
        for(int i=0;i<n;i++){
            if(array[i]%2==0){
                par[conteopares]=array[i];
                conteopares++;
            }else{
                impar[conteoimpares]=array[i];
                conteoimpares++;
            }
        }
        System.out.println("");
        System.out.println("Impares");
        for(int i=0;i<conteoimpares;i++){
            System.out.println(impar[i]);
        }
    }
}
