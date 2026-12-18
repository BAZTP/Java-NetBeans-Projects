/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package matricula;

/**
 *
 * @author Bryan
 */
public class Matricula {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
     Profesor p=new Profesor(){};
      p.Profesor("Revelo carlos", 1234, 1234);
      p.ingresarDatos();
  
     Estudiante e=new Estudiante();
     e.Estudiante(1222, "Maria Muños", 1234, "Calculo vectorial", "Calculo Diferencial", "Calculo Integral","Marco Lopez","Angelo Chavez","Andrea Jacome");
     e.imprimirMaterias();
     e.imprimirProfesores();
     e.ingresarDatos();
     
     Materia m=new Materia();
    
      
       
       
    }
    
}
