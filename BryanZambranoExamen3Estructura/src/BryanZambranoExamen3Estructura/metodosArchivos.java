/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BryanZambranoExamen3Estructura;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

/**
 *
 * @author BryanZambrano
 */
public class metodosArchivos {
    
    public void menu(){
        Scanner teclado=new Scanner(System.in);
        int opcion;
        do{
            System.out.println("Bryan Zambrano Examen 3 Estructura de Datos");
            System.out.println("1. Crear un Archivo ");
            System.out.println("2. Visualizar en una estructura ");
            System.out.println("3. Borrar ");
            System.out.println("4.Ordenamiento");
            System.out.println("5. Salir ");
            System.out.println("Ingrese una opcion");
            opcion=teclado.nextInt();
            switch(opcion){
                case 1:{
                    crearArchivo(); 
                    System.out.println("");
                    break;
                }
               
                case 2:{
                    mostrarContenidoArchivo(); 
                    break;
                }
                case 3:{
                    borrarContenidoArchivo(); 
                    
                    break;
                }
                case 4:{   
                  // System.out.println("Ordenamiento");
                 
                   break; 
                }
                case 5:{
                    System.out.println("Gracias ");
                    break;
                }
                default:{
                    System.out.println("Opcion no valida"); 
                }
            }
        }while (opcion!=5);
    }
    
    public void crearArchivo(){
        FileWriter fw=null;
        try{
            fw=new FileWriter("Estudiantes.txt");
            PrintWriter pw=new PrintWriter(fw);
            escribirArchivo(pw);
           
            fw.close();
        }catch (Exception ex) {
            System.out.println("Ocurrio un error "+ex.getMessage());
        }
    }
     public void crearArchivo2(){
         metodosArchivos s=new metodosArchivos();
        FileWriter fw=null;
        try{
            fw=new FileWriter("Ordenado.txt");
            PrintWriter pw=new PrintWriter(fw);
            escribirArchivo2(pw);
          
            
            fw.close();
        }catch (Exception ex) {
            System.out.println("Ocurrio un error "+ex.getMessage());
        }
        
    }
     
    
    public void escribirArchivo(PrintWriter pw)throws Exception{
        
        Scanner scan=new Scanner(System.in);
        Scanner teclado=new Scanner(System.in);
        String valor;
        System.out.println("¿Ingrese cuanto estudiantes desea ingresar?");
        int n=scan.nextInt();
        int[] vector=new int[n];
        for(int i=0; i<n; i++){
             System.out.println("Ingrese su cedula");
        valor=teclado.nextLine();
        pw.println("Cedula: "+valor);
        System.out.println("Ingrese sus nombres");
        valor=teclado.nextLine();
        pw.println("Nombres:"+valor);
            System.out.println("");
        }
        System.out.println("");
    }
 
    public void escribirArchivo2(PrintWriter pw)throws Exception{
        
    
    }
       
     

    public void mostrarContenidoArchivo(){
        FileReader fr =null;
        try{
            File archivo=new File("Estudiantes.txt");
            fr=new FileReader(archivo);
            BufferedReader br=new BufferedReader(fr);
            leerArchivo(br);
        }catch (Exception ex) {
           System.out.println("Error al leer el archivo"); 
        }  
    }
    
    public static void leerArchivo(BufferedReader br)throws Exception{
        String linea;
        linea=br.readLine();
        while (linea!=null) {
            System.out.println(linea);
            linea=br.readLine();
        }
    }
    
    public void borrarContenidoArchivo(){
        try{
            PrintWriter pw=new PrintWriter("Estudiantes.txt");
            pw.close();
        }catch (Exception ex) {
            ex.printStackTrace();
        }
    }
    

}
