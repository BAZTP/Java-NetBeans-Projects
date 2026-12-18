/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package matricula;

/**
 *
 * @author Bryan Zambrano
 */
public class Estudiante extends Profesor{
    private int cedula;
    private String nombre;
    private int codigo=0;
    private String materia1;
    private String materia2;
    private String materia3;
    private String profesor1;
    private String profesor2;
    private String profesor3;



    void Estudiante(int cedula, String nombre, int codigo, String materia1, String materia2, String materia3,String profesor1,String profesor2,String profesor3) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.codigo = codigo;
        this.materia1 = materia1;
        this.materia2 = materia2;
        this.materia3 = materia3;
        this.profesor1=profesor1;
        this.profesor2=profesor2;
        this.profesor3=profesor3;
    }

    
    public void imprimirMaterias() {
        System.out.println("El nombre de la materia1 es: " +this.materia1);
        System.out.println("El nombre de la materia2 es: " +this.materia2);
        System.out.println("El nombre de la materia3 es: " +this.materia3);
    }
    public void imprimirProfesores() {

        System.out.println("Nombre del profesor 1 de la Materia 1: "+this.profesor1);
        System.out.println("Nombre del profesor 2 de la Materia 2: "+this.profesor2);
        System.out.println("Nombre del profesor 3 de la Materia 3: "+this.profesor3 );
    }



    public void ingresarDatos() {

        System.out.println("Ingrese el nombre del estudiante: "+this.nombre);
        System.out.println("Ingrese la Cedula del estudiante:"+this.cedula);
        System.out.println("Ingrese el codigo del estudiante:"+this.codigo);


    }

    public double getCedula() {
            return cedula;
        }
        public int getCodigo() {
            return codigo;
        }

        public void setCodigo(int codigo) {
            this.codigo = codigo;
        }

        public void setCedula(int cedula) {
            this.cedula = cedula;
        }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getMateria1() {
        return materia1;
    }

    public void setMateria1(String materia1) {
        this.materia1 = materia1;
    }

    public String getMateria2() {
        return materia2;
    }

    public void setMateria2(String materia2) {
        this.materia2 = materia2;
    }

    public String getMateria3() {
        return materia3;
    }

    public void setMateria3(String materia3) {
        this.materia3 = materia3;
    }
    
    public String getProfesor1() {
        return profesor1;
    }

    public void setProfesor1(String profesor1) {
        this.profesor1 = profesor1;
    }
    public String getProfesor2() {
        return profesor2;
    }

    public void setProfesor2(String profesor2) {
        this.profesor2 = profesor2;
    }
    public String getProfesor3() {
        return profesor3;
    }

    public void setProfesor3(String profesor3) {
        this.profesor3 = profesor3;
    }
}

