/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vectoresestructuradedatos;
import java.util.Scanner;
/**
 *
 * @author alumnos
 */
public class Metodosvectores {
    private Scanner teclado =new Scanner(System.in);//Instanciar
    private double[] notas;//Declarar el  vector
    private String[] estudiantes;//Declarar el vector tipo string
    //Metodo para ingresar datos al vector
    
    public void IngresarDatos(){
        notas=new double[5];// Definir tamaño del vector
        estudiantes=new String[5];//Definir tamaño vector estudiante
        for (int i=0;i<5;i++){
            System.out.println("Ingresar el nombre estudiante:"+(i+1));
           estudiantes[i]=teclado.next();
            System.out.println("Ingrese la nota "+(i+1));
           notas[i]=teclado.nextDouble();
        }
    }
    public void MostrarDatos(){
        System.out.println("La notas de los estudiantes son:");
         System.out.println("Estudiantes  \t  Notas");
       for (int i=0;i<notas.length;i++){
           System.out.println(estudiantes[i]);
           System.out.println("\t" +notas[i]);
       }
    }
    public void Promedio(){
        double suma=0;
        for (int i=0;i<notas.length;i++){
           suma=suma+notas[i];
       }
       System.out.println("El promedio es:"+(suma/notas.length));
    }
     public void MayorNota(){
        System.out.println("Nota Mayor");
        double mayor=notas [0];
        int pos=0;
       for (int i=0;i<notas.length;i++){
         if (notas[i]>mayor){
           mayor=notas[i];
           pos=i;
       }
         
        }
       System.out.println("Nota mayor es:"+estudiantes[pos]);
       System.out.println("Esta es la posicion:"+mayor);
    }
   
}
