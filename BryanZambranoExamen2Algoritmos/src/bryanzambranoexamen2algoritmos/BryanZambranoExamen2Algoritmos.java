/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bryanzambranoexamen2algoritmos;
import java.util.*;
/**
 *
 * @author Bryan Zambrano
 */
public class BryanZambranoExamen2Algoritmos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
         //Bryan Zambrano  Examen2 Analisis Algoritmos 
        List<Persona> personas = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        System.out.println("Bryan Zambrano 2 Examen");
        System.out.print("Número de personas: ");
        int numPersonas = scanner.nextInt();
        for (int i = 0; i < numPersonas; i++) {
            System.out.println("Persona :" + (i + 1));
            System.out.print("Talla: ");
            double talla = scanner.nextDouble();
            System.out.print("Peso: ");
            double peso = scanner.nextDouble();
            Persona persona = new Persona(talla, peso);
           personas.add(persona);
            System.out.println("");
        }
         System.out.println("1.Ordenar:");
         System.out.println("\nOrdenar por talla de mayor a menor:");
         Collections.sort(personas, new Comparator<Persona>() {
            @Override
            public int compare(Persona p1, Persona p2) {
                return Double.compare(p2.getTalla(), p1.getTalla());
            }
        });
        for (Persona persona : personas) {
            System.out.println("Talla : " + persona.getTalla()+"  m");
          
        }  
          System.out.println("");
         System.out.println("\nOrdenado por peso de menor a mayor:");
         Collections.sort(personas, new Comparator<Persona>() {
            @Override
            public int compare(Persona p1, Persona p2) {
                return Double.compare(p1.getPeso(), p2.getPeso());
            }
        });

        for (Persona persona : personas) {
            System.out.println(" Peso: " + persona.getPeso());
        }
        System.out.println("");
        double maxTalla = personas.get(0).getTalla();
        double minPeso = personas.get(0).getPeso();
        System.out.println("2.Buscar");
        System.out.println("Máxima talla: " + maxTalla+ " m");
        System.out.println("Mínimo peso: " + minPeso+  " Kg");
    }
    
}
class  Persona {
    private double talla;
    private double peso;

    public Persona(double talla, double peso) {
        this.talla = talla;
        this.peso = peso;
    }

    public double getTalla() {
        return talla;
    }

    public double getPeso() {
        return peso;
    }
}