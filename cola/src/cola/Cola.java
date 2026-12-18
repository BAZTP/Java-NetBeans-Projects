/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cola;
import java.util.LinkedList;
import java.util.Random;
/**
 *
 * @author Bryan Zambrano
 */
public class Cola {
    private final static Random random = new Random();
   
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args)throws InterruptedException  {
        // TODO code application logic here
        
        int numeroPersonasAleatorias = random.nextInt(10, 30);
        LinkedList<Persona> personas = new LinkedList<>();
      
      for(int i = 0; i < numeroPersonasAleatorias; i++) {
         personas.add(new Persona("Persona " + (i + 1)));
      }
      System.out.println("----------- Personas -----------");
      personas.forEach(persona -> {
         System.out.println(persona.getNombre());
      });
      System.out.println("---------------------------------");
      
      System.out.println("Total de personas en la cola: " + personas.size());
      
      System.out.println(
        "Tiempo estimado de atención: " + tiempoAtencion(personas.size()) + " minutos");
      
      for(int i = 0; i < numeroPersonasAleatorias; i++) {
         System.out.println("Atendiendo a " + personas.pop().getNombre());
         Thread.sleep(tiempoAtencion(personas.size()) * 5000L);
         if(i % 3 == 0) {
            personas.add(new Persona("Persona " + (i + 2 + personas.size())));
            System.out.println("Se ha agregado una nueva persona a la cola");
            System.out.println(
               "Ultima persona en la cola: " + personas.getLast().getNombre());
        }
         
      }
      
   }
   
   private static int tiempoAtencion(int numeroPersonas) {
      return (numeroPersonas * 5) / 30;
   }


}
    

