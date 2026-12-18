/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejemploiterador;
import java.util.*;
/**
 *
 * @author alumnos
 */
public class EjemploIterador {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Vector v=new Vector();
        for(int i=1;i<=10;i++){
            v.add(new String("Mensaje"+i));
        }
        System.out.println("Elemento del vector recorrido ´por Iterator:");
        String mensaje;
        Iterator iterator=v.iterator();
        while(iterator.hasNext()){
            mensaje=(String)iterator.next();
            System.out.println(mensaje);
            iterator.remove();
        System.out.println("Elemento despues de remover Iterador");
        iterator=v.iterator();
        }
        while(iterator.hasNext()){
            mensaje=(String)iterator.next();
        System.out.println(mensaje);
        }
    }
}
