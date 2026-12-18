/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practica1estructuradedatos;
import java.util.*;
/**
 *
 * @author Bryan Zambrano
 */
public class Practica1EstructuradeDatos {
    Scanner Ingrese2=new Scanner(System.in); 
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Practica1EstructuradeDatos Ingrese=new Practica1EstructuradeDatos();
        String[] nombre=new String[4];
        double[][]mediaM1=new double[4][3];
        double[]mediaT2=new double[4];
        System.out.println("Ingrese el nombre de los paises");
        Ingrese.enterStrings(nombre);        
        System.out.println("Ingrese la temperatura");
        Ingrese.enterDoubles(mediaM1);
        System.out.println("Pais\t  Temperatura media     ");
        Ingrese.printMedia(nombre,mediaM1);
        Ingrese.mediaTrimestral(mediaM1,mediaT2);
        System.out.println("Pais\t  Temperatura media trimestral");
        Ingrese.printMedia(nombre,mediaM1);
        System.out.println("");
        int posicion=Ingrese.paisMayor(mediaT2);
        System.out.println("El pais con mayor temperatura trimestral es:"+nombre[posicion]+": "+mediaT2[posicion]);
    }
    public double[][] enterDoubles(double[][] vector){
       for(int i=0;i<vector.length;i++){
           for(int j=0;j<vector[i].length;j++){
               System.out.println("Ingrese la temperatura :"+(j+1)+" media del pais :"+(i+1)); 
               vector[i][j]=Ingrese2.nextDouble();
           }
       } 
        return vector;
    }
    public void enterStrings (String[]vector){
        for(int i=0;i<vector.length;i++){
            System.out.println("Ingrese el nombre:"+(i+1));
            vector[i]=Ingrese2.nextLine();
        }
    }
   public void printMedia(String[] vector, double[][] vector2){
       for(int i=0;i<vector.length;i++){
           System.out.println(vector[i]+"\t "+vector2[i][0]+","+vector2[i][1]+","+vector2[i][2]);
       }
   }
   public void printMediaTrim(String[]vector,double[]vector2){
       for(int i=0;i<vector.length;i++){
           System.out.println(vector[i]+"\t "+vector2[i]);
       }
   }
   public void mediaTrimestral(double[][]media, double[]mediaTri){
       for(int i=0;i<mediaTri.length;i++){
           double acumulador=0;
           for(int j=0;j<media[0].length;j++){
               acumulador+=media[i][j];
           }
           mediaTri[i]=acumulador/media[0].length;
           
       }
   }
   public int paisMayor(double[]mediaTri){
       int mayor=0;
       double numMayor=0;
       for(int i=0;i<mediaTri.length;i++){
           if(mediaTri[i]>numMayor)
               numMayor=mediaTri[i];
           mayor=i;
       }
      return mayor;
   }
}
