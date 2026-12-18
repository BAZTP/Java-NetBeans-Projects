/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bryanzambranolistas;
import java.util.*;
/**
 *
 * @author alumnos
 */
public class BryanZambranoListas {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner Ingresar =new Scanner(System.in);
        Metodos Listas=new Metodos();
        String opcion;
        int i=0;
        String name;
        double nota1,nota2,nota3;
        do{
            i++;
            System.out.println("Ingrese el nombre del estudiante ");
            name=Ingresar.next();
            System.out.println("Ingrese la nota 1");
            nota1=Ingresar.nextDouble();
            System.out.println("Ingrese la nota 2");
            nota2=Ingresar.nextDouble();
            System.out.println("Ingrese la nota 3");
            nota3=Ingresar.nextDouble();
            Listas.insertPosition(i, nota1, nota2, nota3, name);
            System.out.println("Desea continuar ");
            opcion=Ingresar.next();
        }while(opcion.compareToIgnoreCase("N")!=0);
        Listas.promedio();
        Listas.s();
        System.out.println("Promedio general:"+Listas.promediogeneral());
        
    }
    
}
