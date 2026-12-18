/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package examen2bryanzambranoestructura;

/**
 *
 * @author Bryan Zambrano
 */
public class Examen2BryanZambranoEstructura {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
         Metodos mp = new Metodos();
        mp.vacia();
        mp.encolar("pc1", "file1.doc",12);
        mp.encolar("pc2", "file2.doc",512);
        mp.encolar("pc3", "file3.doc",112);
        mp.encolar("pc4", "file4.doc",102);
        mp.encolar("pc5", "file5.doc",10);
        mp.encolar("pc6", "file6.doc",5);
        System.out.println("Todos los datos a imprimir: ");
        mp.imprimir();
        System.out.println("");
        System.out.println("El arhivo mas pesados es: ");
        mp.pesoArchivo();
        mp.imprimirArchivo();
        System.out.println("");
        System.out.println("Proceso de ejecucion de los archivos: ");
        mp.imprimir();
        mp.desencolar();
        mp.imprimir();
        mp.desencolar();
        mp.imprimir();
        mp.desencolar();
        mp.imprimir();
        mp.desencolar();
        mp.imprimir();
        mp.desencolar();
    }
    
}
