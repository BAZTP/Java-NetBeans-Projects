/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bryanzambranovectores;
import java.util.*;
/**
 *
 * @author Bryan Zambrano
 */
public class BryanZambranoVectores {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
         Scanner entrada=new Scanner(System.in);
         Ordenamiento ao=new Ordenamiento();
         int arreglo[]=new int[10];
        for(int i=0;i<10;i++){
            System.out.println("Ingrese el numero:"+(i+1));
            arreglo[i]=entrada.nextInt();
        } 
        System.out.println("El vector original");
        ao.mostrar(arreglo);
        System.out.println("Ascendente");
        ao.burbuja(arreglo);
        ao.mostrar(arreglo);
        System.out.println("Descedente");
        ao.burbuja2(arreglo);
        ao.mostrar(arreglo);
        System.out.println("Busqueda Lineal");
         int elementoBuscar,posicion;
        System.out.println("Ingrese el numero que desea buscar");
        elementoBuscar=entrada.nextInt();
        posicion= bryanzambranovectores(arreglo,elementoBuscar);
        System.out.println("El elemento se encuentra en la posicion:"+posicion);
        System.out.println("Promedio");
        double total=0;
        for(int i=0;i<arreglo.length;i++){
            total+=arreglo[i];
            
        }
        System.out.println("El promedio es:"+(total/arreglo.length));
        System.out.println("Mayor al promedio");
        int mayor,menor;
        mayor=menor=arreglo[0];
        for(int i=0;i<arreglo.length;i++){
            if(arreglo[i]>mayor){
                mayor=arreglo[i];  
            }
            if(arreglo[i]<menor){
                menor=arreglo[i];
            } 
        }
        System.out.println("Los valores mayores son al promedio:"+mayor);
    }

    private static int bryanzambranovectores(int[] arreglo, int x) {
        int posicion=-1;
        for(int i=0;i<arreglo.length;i++){
            if(arreglo[i]==x){
                posicion=i;
                break;
            } 
        }
        return posicion;
    }

  
}
