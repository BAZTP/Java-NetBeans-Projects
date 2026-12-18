/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practica5;

/**
 *
 * @author alumnos
 */
public class Practica5 {
    public static void main(String[] args) {
        // TODO code application logic here
        Entrenador entre=new Entrenador("Vicente","Del Bosque");
        Futbolista futb=new Futbolista("Andres","Iniesta");
        Masajista masaj=new Masajista("Raúl","Matinez");
        PreparadorFisico preFis=new PreparadorFisico("Ruben","De La Torre");
       
        System.out.println("Todos los integrates comienzan una concentracion.(Todos ejecutan el mismo método)");
        System.out.print(entre.nombre+" "+entre.apellidos+" -> ");
        entre.concentrarse();
        System.out.println("");
        System.out.print(futb.nombre+" "+futb.apellidos+" -> ");
        futb.concentrarse();
        System.out.println("");
        System.out.print(masaj.nombre+" "+masaj.apellidos+" -> ");
        masaj.concentrarse();
        System.out.println("");
        System.out.print(preFis.nombre+" "+preFis.apellidos+" -> ");
        preFis.concentrarse();
        System.out.println("");
        System.out.println("");
        
        System.out.println("Todos los integrates viajan para jugar un partido. (Todos ejecutan el mismo método)");
        System.out.print(entre.nombre+" "+entre.apellidos+" -> ");
        entre.viajar();
        System.out.println("");
        System.out.print(futb.nombre+" "+futb.apellidos+" -> ");
        futb.viajar();
        
        System.out.println("");
        System.out.print(masaj.nombre+" "+masaj.apellidos+" -> ");
        masaj.viajar();
        System.out.println("");
        System.out.print(preFis.nombre+" "+preFis.apellidos+" -> ");
        preFis.viajar();
         
        System.out.println("");
        System.out.println("");
        
        
        System.out.println("Entrenamiento:Todos los integrates tienen su funcion en un entrenamiento(Especializacion)");
        System.out.print(entre.nombre+" "+entre.apellidos+" -> ");
        entre.entrenamiento();
        System.out.println("");
        System.out.print(futb.nombre+" "+futb.apellidos+" -> ");
        futb.entrenamiento();
        System.out.println("");
        System.out.print(masaj.nombre+" "+masaj.apellidos+" -> ");
        masaj.entrenamiento();
        System.out.println("");
        System.out.print(preFis.nombre+" "+preFis.apellidos+" -> ");
        preFis.entrenamiento();
        
        
        System.out.println("");
        System.out.println("");
        
        
        System.out.println("Partido de Futbol:Todos los integrantes tienen su funcion en un partido(Especializacion)");
        System.out.print(entre.nombre+" "+entre.apellidos+" -> ");
        entre.partidoFutbol();
        System.out.println("");
        System.out.print(futb.nombre+" "+futb.apellidos+" -> ");
        futb.partidoFutbol();
        System.out.println("");
        System.out.print(masaj.nombre+" "+masaj.apellidos+" -> ");
        masaj.partidoFutbol();
        System.out.println("");
        System.out.print(preFis.nombre+" "+preFis.apellidos+" -> ");
        preFis.partidoFutbol();
        
        System.out.println("");
        System.out.println("");
        
        System.out.println("Planificar Entrenamiento:Solo el entrenador tiene el metodo para planificar un entrenamiento:");
        System.out.print(entre.nombre+" "+entre.apellidos+" -> ");
        entre.planificarEntrenamiento();
        
        System.out.println("");
        System.out.println("");
        System.out.println("Entrevista:Solo el futbolista tiene el metodo para dar una entrevista:");
        System.out.print(futb.nombre+" "+futb.apellidos+" -> ");
        futb.entrevista();
        
        System.out.println("");
        System.out.println("");
        System.out.println("Masaje:Solo el masajista tiene el metodo para dar un masaje:");
        System.out.print(masaj.nombre+" "+masaj.apellidos+" -> ");
        masaj.darMasaje();
       
        System.out.println("");
        System.out.println("");
        System.out.println("Preparador Fisico:Solo el Preparador Fisico Planea la preparacion del jugador");
        System.out.print(preFis.nombre+" "+preFis.apellidos+" -> ");
        preFis.planPreparacion();
        System.out.println("");
      
    }
    
    
}
