/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bazt;
import java.util.*;
/**
 *
 * @author alumnos
 */
public class BAZT {
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
       int opc=1;
       do{
        do{
            Scanner leer=new Scanner(System.in);
      
            System.out.println("Examen");
            System.out.println("Menu");
            System.out.println("1.Suma");
            System.out.println("2.Potencia");
            System.out.println("3.Promedio");
            System.out.println("4.Factorial");
            System.out.println("5.Salir");
            System.out.println("Elige una opcion");
            opc=leer.nextInt(); 
        }while(opc >=6||opc<=0);    
        switch(opc){
         case 1:
          Scanner leer=new Scanner(System.in);
         exa calc1=new exa();
         System.out.print("Ingrese el valor de a: ");
          int a=leer.nextInt();
         System.out.print("Ingrese el valor de b: ");
         int b=leer.nextInt();
         calc1.seta(a);
         calc1.setb(b);
         int SumaResultado=calc1.Suma(calc1.geta(), calc1.getb());
         System.out.println("La suma de los valores es: "+SumaResultado);
         break;
        case 2 :
            System.out.println("Potencia");  
            Scanner p=new Scanner(System.in);
            System.out.println("Ingrese numero de la base");
            int base=p.nextInt();
            System.out.println("Ingrese numero del exponente");
            int exponente=p.nextInt();
            System.out.println("Potencia:"+Potencia(base,exponente));
            System.out.println("----------");
           break;
        case 3:
           Scanner Ingrese=new Scanner(System.in);
            int p1,p2,p3,promedio,Suma;
            System.out.println("Promedio");  
            System.out.println("Ingrese las nota 1");
            p1=Ingrese.nextInt();
            System.out.println("Ingrese las nota 2");
            p2=Ingrese.nextInt();
            System.out.println("Ingrese las nota 3");
            p3=Ingrese.nextInt();
            Suma=p1+p2+p3;
            promedio =Suma/3;
            System.out.println("El promedio es:"+promedio);
            System.out.println("");
             System.out.println("----------");
            break;
        case 4:
            System.out.println("Factorial");
            int fac=1,numero;
            Scanner Ingres=new Scanner(System.in);
            System.out.println("Ingrese un Numero:");
            numero=Ingres.nextInt();
            for(int i= numero;i>0;i--){
            fac=fac*i;
           }
           System.out.println("El factorial es :"+fac);
           System.out.println("");
            System.out.println("----------");
            break ; 
        default:
            System.out.println("Adios");
       }       
   }while(opc <5);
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
 
