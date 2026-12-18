/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package informe4cuestionario;
import java.util.*;
/**
 *
 * @author Bryan Zambrano
 */
public class Informe4Cuestionario {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        // TODO code application logic here
        int total=0;
        int suma1=0;
        int suma2=0;
        ArrayList<ArrayList<Integer>> matrix=new ArrayList<>(3);
        Scanner scan=new Scanner(System.in);
        for(int i=0; i<3; i++){
            matrix.add(new ArrayList(4));
        }
        for(int i=0; i<3; i++){
            for(int j=0; j<4; j++){
                System.out.println("Ingrese el valor fila "+(i+1)+" y columna "+(j+1)+": ");
                int num=scan.nextInt();
                matrix.get(i).add(num);
                total+=num;
                if(num>0){
                    suma1++;
                }
                if(num%2==0){
                    suma2+=num;
                }
            }
        }
        System.out.println("\nLos datos de la matriz ingresados son:");
        for(int i=0; i<matrix.size(); i++){
            for(int j=0; j<matrix.get(i).size(); j++){
                System.out.print(matrix.get(i).get(j)+" ");
            }
        }
        System.out.println("Promedio general: "+((float)total/12));
        System.out.println("Porcentaje de positivos : "+((suma1*100)/12)+"%");
        System.out.println("Sumatoria pares : "+suma2);
    }
    
}
