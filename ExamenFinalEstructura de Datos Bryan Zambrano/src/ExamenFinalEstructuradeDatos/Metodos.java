/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ExamenFinalEstructuradeDatos;
import java.io.*;
import java.util.*;
/**
 *
 * @author Bryan Zambrano
 */
public class Metodos {
    public void menu(){
        Scanner teclado=new Scanner(System.in);
        int opcion;
        do{
            System.out.println("Examen Final Estructura de Datos- Bryan Zambrano ");
            System.out.println("1. Crear Archivo");
            System.out.println("2. Apellido y Nombre Ordenamiento");
            System.out.println("3. Provincia Ordenamiento");
            System.out.println("4. Cedula Ordenamiento");
            System.out.println("5. Salir");
            System.out.println("Escoga una opcion");
            opcion=teclado.nextInt();
            switch(opcion){
                case 1:{
                    createFile();
                    break;
                }
                case 2:{
                    System.out.println("");
                    System.out.println("Apellido y Nombre:");
                    showContentFile1();
                    mostrarContenidoArchivo0();
                    System.out.println("");
                    break;
                }
                case 3:{
                    System.out.println("");
                    System.out.println("Provincia:");
                    showContentFile2();
                    mostrarContenidoArchivo1();
                    System.out.println("");
                    break;
                }
                case 4:{
                   System.out.println("");
                   System.out.println("Cedula:");
                   showContentFile3();
                   mostrarContenidoArchivo2();
                   System.out.println("");
                    break;
                }
                case 5:{
                    System.out.println("");
                    System.out.println("Gracias ");
                    break;
                }
                default:{
                    System.out.println("Opcion incorrecta"); 
                }
            
            
            }
        }while (opcion!=5);
    }
    public void createFile(){
        FileWriter fw=null;
        try{
            fw=new FileWriter( "Cne.txt");
            PrintWriter pw=new PrintWriter(fw);
            writeFile(pw);
            fw.close();
        }catch(Exception e){
            System.out.println("Ha ocurrido un error: "+e.getMessage());
        }
    }
    
    public void writeFile(PrintWriter pw) throws Exception{
        Scanner scan=new Scanner(System.in);
        String nombre, cedula,provincia;
        do{
            System.out.println("Ingrese su apellidos y nombres:");
            nombre=scan.nextLine();
            if(!nombre.equals("N")){
                System.out.println("Ingrese la cedula:");
                cedula=scan.nextLine();
                System.out.println("Ingrese la provincia:");
                provincia=scan.nextLine();
                pw.println(nombre+" : "+cedula+" : "+provincia);
                
            }
        }while(!nombre.equals("N"));
        
    }
    
    public void showContentFile1(){
        FileReader fr=null;
        try{
            File archivo=new File("Cne.txt");
            fr=new FileReader(archivo);
            BufferedReader br=new BufferedReader(fr);
            readFile1(br);

        }catch(Exception e){
            System.out.println("Ocurrio");
        }
    } 
    public void showContentFile2(){
        FileReader fr=null;
        try{
            File archivo=new File("Cne.txt");
            fr=new FileReader(archivo);
            BufferedReader br=new BufferedReader(fr);
            readFile2(br);
            
        }catch(Exception e){
            System.out.println("Ocurrio");
        }
    }
     public void showContentFile3(){
        FileReader fr=null;
        try{
            File archivo=new File("Cne.txt");
            fr=new FileReader(archivo);
            BufferedReader br=new BufferedReader(fr);
            readFile3(br);
            
        }catch(Exception e){
            System.out.println("Ocurrio");
        }
    } 
    public static void readFile1(BufferedReader br) throws Exception{
        ArrayList<Personas> lista=new ArrayList<>();
        String linea;
        linea=br.readLine();
        while(linea!=null){
            StringTokenizer token=new StringTokenizer(linea,":");
            Personas pt=new Personas();
            pt.nombre=token.nextToken();
            pt.cedula=token.nextToken();
            pt.provincia=token.nextToken();
            lista.add(pt);
            
          // System.out.println(linea);
            linea=br.readLine();
        }
        ordenar1(lista);
    }
    public static void ordenar1(ArrayList<Personas> lista){
        for(int i=0; i<lista.size()-1;i++){
            for(int j=0; j<lista.size()-i-1;j++){
                if(lista.get(j).nombre.compareToIgnoreCase(lista.get(j+1).nombre)>0){
                    Personas aux=lista.get(j);
                    lista.set(j,lista.get(j+1));
                    lista.set(j+1, aux);
                }
            }
        }
        FileWriter fw=null;
        try{
            fw=new FileWriter( "Zambrano.txt");
            PrintWriter pw=new PrintWriter(fw);
            writeFile(pw,lista);
            fw.close();
        }catch(Exception e){
            System.out.println("Ha ocurrido un error: "+e.getMessage());
        }
    }
    public static void writeFile(PrintWriter pw, ArrayList<Personas> lista) throws Exception{
        for(int i=0;i<lista.size();i++){
            pw.println(lista.get(i).toString());
        }
    }
    //Provincia 
    public static void readFile2(BufferedReader br) throws Exception{
        ArrayList<Provincia> lista=new ArrayList<>();
        String linea;
        linea=br.readLine();
        while(linea!=null){
            StringTokenizer token=new StringTokenizer(linea,":");
            Provincia pt=new Provincia();
            pt.nombre=token.nextToken();
            pt.cedula=token.nextToken();
            pt.provincia=token.nextToken();
            lista.add(pt);
            
           //System.out.println(linea);
           linea=br.readLine();
        }
        ordenar2(lista);
    }
    public static void ordenar2(ArrayList<Provincia> lista){
       for(int i=0; i<lista.size()-1;i++){
            for(int j=0; j<lista.size()-i-1;j++){
                if(lista.get(j).provincia.compareToIgnoreCase(lista.get(j+1).provincia)>0){
                    Provincia aux=lista.get(j);
                    lista.set(j,lista.get(j+1));
                    lista.set(j+1, aux);
                }
            }
        }
       FileWriter fw=null;
       try{
            fw=new FileWriter("Provincia.txt");
            PrintWriter pw=new PrintWriter(fw);
            writeFile2(pw,lista);
            
            fw.close();
        }catch(Exception e){
            System.out.println("Ha ocurrido un error: "+e.getMessage());
        }
    }
    public static void writeFile2(PrintWriter pw, ArrayList<Provincia> lista) throws Exception{
        for(int i=0;i<lista.size();i++){
            pw.println(lista.get(i).toString());
        }
    }
    //Cedula  
    public static void readFile3(BufferedReader br) throws Exception{
        ArrayList<Cedula> lista=new ArrayList<>();
        String linea;
        linea=br.readLine();
        while(linea!=null){
            StringTokenizer token=new StringTokenizer(linea,":");
            Cedula pt=new Cedula();
            pt.nombre=token.nextToken();
            pt.cedula=token.nextToken();
            pt.provincia=token.nextToken();
           lista.add(pt);
            
           //System.out.println(linea);
           linea=br.readLine();
        }
        ordenar3(lista);
    }
    public static void ordenar3(ArrayList<Cedula> lista){
       for(int i=0; i<lista.size()-1;i++){
            for(int j=0; j<lista.size()-i-1;j++){
                if(lista.get(j).cedula.compareToIgnoreCase(lista.get(j+1).cedula)>0){
                    Cedula aux=lista.get(j);
                    lista.set(j,lista.get(j+1));
                    lista.set(j+1, aux);
                }
            }
        }
       FileWriter fw=null;
       try{
            fw=new FileWriter("Cedula.txt");
            PrintWriter pw=new PrintWriter(fw);
            writeFile3(pw,lista);
            fw.close();
        }catch(Exception e){
            System.out.println("Ha ocurrido un error: "+e.getMessage());
        }
    }
    public static void writeFile3(PrintWriter pw, ArrayList<Cedula> lista) throws Exception{
        for(int i=0;i<lista.size();i++){
            pw.println(lista.get(i).toString());
        }
    }
    //imprimir 1
    public void mostrarContenidoArchivo0(){
        FileReader fr =null;
        try{
           File archivo=new File("Zambrano.txt");
            fr=new FileReader(archivo);
            BufferedReader br=new BufferedReader(fr);
            leerArchivo(br);
        }catch (Exception ex) {
           System.out.println("Error al leer el archivo"); 
        }  
    }
    
    public static void leerArchivo0(BufferedReader br)throws Exception{
        String linea;
        linea=br.readLine();
        while (linea!=null) {
            System.out.println(linea);
            linea=br.readLine();
        }
    }
    //imprimir 2
    public void mostrarContenidoArchivo1(){
        FileReader fr =null;
        try{
           File archivo=new File("Provincia.txt");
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
    //imprimir 3
    public void mostrarContenidoArchivo2(){
        FileReader fr =null;
        try{
            File archivo=new File("Cedula.txt");
            fr=new FileReader(archivo);
            BufferedReader br=new BufferedReader(fr);
            leerArchivo(br);
        }catch (Exception ex) {
           System.out.println("Error al leer el archivo"); 
        }  
    }
    
    public static void leerArchivo2(BufferedReader br)throws Exception{
        String linea;
        linea=br.readLine();
        while (linea!=null) {
            System.out.println(linea);
            linea=br.readLine();
        }
    }
    
}
