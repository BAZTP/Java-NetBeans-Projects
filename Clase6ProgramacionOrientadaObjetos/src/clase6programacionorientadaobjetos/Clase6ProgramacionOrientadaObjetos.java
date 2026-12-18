/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package clase6programacionorientadaobjetos;

/**
 *
 * @author Bryan Zambrano
 */
public class Clase6ProgramacionOrientadaObjetos {

    /**
     * @param args the command line arguments
     */
     int id=0;
    String nombre="Ryan", marca="Samsung", modelo="S9";
    double precio=339.33;
    public static void main(String[] args) {
        // TODO code application logic here
        Clase6ProgramacionOrientadaObjetos cell=new Clase6ProgramacionOrientadaObjetos();
        cell.mostrarDatos();
    }
    public void mostrarDatos(){
            System.out.println("Factura");
            System.out.println("C.I: "+id);
            System.out.println("Nombre: "+nombre);
            System.out.println("Marca: "+marca);
            System.out.println("Modelo: "+modelo);
            System.out.println("Precio: $"+precio); 
        }
    
}
