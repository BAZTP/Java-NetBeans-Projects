/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bryanzambrano;
import java.util.*;
/**
 *
 * @author Bryan Zambrano
 */
public class BryanZambrano {
  int codigo;
  String nombre;
   String asignatura;
   float promedio;
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner leer=new Scanner(System.in);
        int opc=1;
        do{
        do{
        System.out.println("1.");
        System.out.println("2.");
        System.out.println("3.");
        System.out.println("4.");
        System.out.println("5.Salir ");
        
        System.out.print("Escoga una opcion: ");
         System.out.println("");
        opc=leer.nextInt();
        }while(opc >=6||opc<=0);
        switch(opc){
            case 1:
               int factorial=1,numero;
               Scanner Ingrese=new Scanner(System.in);
                System.out.println("Ingrese un Numero");
                numero=Ingrese.nextInt();
                for(int i= numero;i>0;i--){
                    factorial=factorial*i;
                }
                System.out.println("El factorial de:"+numero+"  es :"+factorial);
                break;
            case 2:
               float numero1, numero2,numero3, resultado;
               Scanner entrada=new Scanner(System.in);
           System.out.print("Introduce primer número: ");                                             
           numero1 = entrada.nextFloat();
           System.out.print("Introduce segundo número: ");
           numero2 = entrada.nextFloat();
           System.out.print("Introduce segundo número: ");
           numero3 = entrada.nextFloat();
           resultado = minimo3(numero1, numero2,numero3);
           System.out.println("El menor es : " + resultado);
                break;
            case 3:  
                
                BryanZambrano a= new BryanZambrano ();
                System.out.println("****************************** ");
                System.out.println("Ingrese los datos del alumno");
                a.ingresar();
                System.out.println("****************************** ");
                System.out.println("Muestra los datos del alumno  ");
                a.mostrar();
            case 4:
                Scanner p=new Scanner(System.in);
                System.out.println("Ingrese numero de la base");
                int base=p.nextInt();
                System.out.println("Ingrese numero del exponente");
                int exponente=p.nextInt();
                System.out.println("Potencia:"+Potencia(base,exponente));
            default:
                System.out.println("");
                break;
            } 
       }while(opc!=5); 
    }
     public static float minimo3(float a, float b, float c){
        float mini;
        if(a<b && a<c){
           mini=a;
        }else{
            if(b<a && b<c ){
                mini=b;
            }else{
                mini=c;
            }
        }
        return mini;
    }  
      public void ingresar(){
          Scanner Ingresar=new Scanner (System.in);
       System.out.println("Ingrese el codigo del alumno");
       codigo= Ingresar.nextInt();
       System.out.println("Ingrese el nombre del alumno");
       nombre= Ingresar.next();
       System.out.println("Ingrese la asignatura del estudiante");
       asignatura= Ingresar.next();
       System.out.println("Ingrese el promedio del alumno");
       promedio= Ingresar.nextFloat();
   }
    public void mostrar(){
        System.out.println("El codigo del alumno es :"+codigo);
        System.out.println("El nombre del alumno es :"+nombre);
        System.out.println("La asignatura del alumno es: "+asignatura);
        System.out.println("El promedio del alumno es :"+promedio);
        
    }
    public static int Potencia(int base ,int exponente){
     if (exponente==0)
     {
        return 1;
     }else{
         return base*Potencia(base,exponente-1);
     }
    }
}
