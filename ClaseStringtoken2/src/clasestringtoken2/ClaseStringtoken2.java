/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package clasestringtoken2;
import java.util.*;
import java.util.StringTokenizer;
/**
 *
 * @author Bryan Zambrano
 */
public class ClaseStringtoken2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
         String token;
        String texto1="La programacion Orientada a objetos ";
        String texto2="jaja ";
        StringTokenizer tokenizer1=new  StringTokenizer(texto1);
        StringTokenizer tokenizer2=new  StringTokenizer(texto2);
        while(tokenizer2.hasMoreTokens()){
            token=tokenizer2.nextToken();
            System.out.println("El token es:"+token);
        }
    }
    
}
