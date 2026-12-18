/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bryanzambranocorrecionprogramacionorientadaobjetos;
import java.util.*;
/**
 *
 * @author Bryan Zambrano
 */
public class BryanZambranoCorrecionProgramacionOrientadaObjetos {

    /**
     * @param args the command line arguments
     */
    private double resultado;
    Scanner scan=new Scanner(System.in);
    public static void main(String[] args) {
        // TODO code application logic here
                try{
            int opc=1;
            BryanZambranoCorrecionProgramacionOrientadaObjetos Ingresar=new BryanZambranoCorrecionProgramacionOrientadaObjetos();
            Operaciones op=new Operaciones();
            do{
                do{
                    Scanner scan=new Scanner(System.in);
                    if(opc<1 || opc>5)
                        System.out.println("Esa no es una opcion correcta");
                    System.out.println("\tMenu\t");
                    System.out.println("1.Suma");
                    System.out.println("2.Potencia");
                    System.out.println("3.Promedio");
                    System.out.println("4.Factorial");
                    System.out.println("5.Salir");
                    opc=scan.nextInt();
                    System.out.println("");
                    switch(opc){
                        case 1:
                            Ingresar.setters(op.suma());
                            System.out.print(" "+Ingresar.getters());
                            System.out.println("");
                            break;
                        case 2:
                            Ingresar.setters(op.potencia());
                            System.out.print(" "+Ingresar.getters());
                            System.out.println("");
                            break;
                        case 3:
                            Ingresar.setters(op.promedio());
                            System.out.print(" "+Ingresar.getters());
                            System.out.println("");
                            break;
                        case 4:
                            Ingresar.setters(op.factorial());
                            System.out.print(" "+Ingresar.getters());
                            System.out.println("");
                            break;
                        case 5:
                            System.out.println("");
                            break;
                        default:
                            break;
                    }
                }while(opc<1 || opc>5);
            }while(opc!=5); 
        }catch(Exception e){
            System.out.println("Existe un error: "+e);
        } 
    }
    public double getters(){
        return resultado;
    }
    public double setters( double number){
        return resultado=number;
    }
}
    

