/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package correcionpoo2_2;
import java.util.*;
/**
 *
 * @author Bryan Zambrano
 */
public class CorrecionPOO2_2 {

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
        
        System.out.println("Impares");
        for(int i=0;i<conteoimpares;i++){
            System.out.println(impar[i]);
        }
        System.out.println("Pares");
        for(int i=0;i<conteopares;i++){
            System.out.println(par[i]);
        }
         int max, min;
         max=min=array[0];
        for (int i = 0; i < array.length; i++) {    
        if(array[i]>max){
            max=array[i]; 
        }
        if(array[i]<min){
            min=array[i]; 
         }
       }
        System.out.println("Maximo:"+max); 
        System.out.println("Minimo:"+min);
        int total=0;
        String temp="";
        for(int i=0;i<array.length;i++){ 
           temp= temp+" :"+array[i];
            total=total+array[i];
        }
        System.out.println("Suma :"+total);
    }
    
}
