/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication5;

/**
 *
 * @author alumnos
 */
public class JavaApplication5 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        System.out.println("Tabla de multiplicar del 1 al 10");
        for(int i=1;i<=20;i++){
           System.out.println("Tabla del:" +i);
             for(int j=1;j<=20;j++){
                  System.out.println(i+"*"+j+"="+i*j);
                } 
            }
    }
}
