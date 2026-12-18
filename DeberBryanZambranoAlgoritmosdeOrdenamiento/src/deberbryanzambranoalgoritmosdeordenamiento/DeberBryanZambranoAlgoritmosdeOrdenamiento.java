/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package deberbryanzambranoalgoritmosdeordenamiento;

/**
 *
 * @author Bryan Zambrano
 */
public class DeberBryanZambranoAlgoritmosdeOrdenamiento {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int v[] = {6, 5, 3, 1, 8, 7, 2, 4};
        Ordenamiento ao = new Ordenamiento();
        System.out.println("Algoritmos de Ordenamiento");
        System.out.println("El vector original");
       ao.mostrar(v);
        System.out.println("Metodo Quick");
       ao.AlgoritmoQuick(v);
       ao.mostrar(v);
        System.out.println("Metodo Shell");
         ao.shell(v);
         ao.mostrar(v);
        System.out.println("Metodo Insercion");
        ao.insercion(v);
        ao.mostrar(v);
    }

}
