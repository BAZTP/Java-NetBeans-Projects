/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package clasesringtoken;
import java.util.*;
import java.util.StringTokenizer;
/**
 *
 * @author alumnos
 */
public class ClaseSringtoken {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        String token;
        String texto1="La programacion Orientada a objetos ";
        StringTokenizer tokenizer1=new  StringTokenizer(texto1);
        while(tokenizer1.hasMoreTokens()){
            token=tokenizer1.nextToken();
            System.out.println("El token es:"+token);
        }
    }
    
}
