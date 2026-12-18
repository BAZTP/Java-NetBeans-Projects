/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejemplohashtable;
import java.util.Hashtable;
/**
 *
 * @author alumnos
 */
public class EjemploHashTable {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Hashtable tabla=new Hashtable();
        tabla.put("Hola", "Hello");
        tabla.put("Mundo", "Work");
        tabla.put("Estudiante","Student");
        String clave;
        clave="Hola";
        System.out.println("La palabra  "+clave+"  en ingles es :"+tabla.get(clave));
        clave="Mundo";
        System.out.println("La palabra  "+clave+"  en ingles es :"+tabla.get(clave));
        clave="Estudiante";
        System.out.println("La palabra  "+clave+"  en ingles es :"+tabla.get(clave));
     
}

}
    

