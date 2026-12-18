/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package clase4poo3;

/**
 *
 * @author Bryan Zambrano
 */
public class Clase4POO3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Operaciones obj1=new Operaciones();
       int resultado;
       int a,b;
       obj1.setnumero1(5);
       obj1.setnumero2(8);
       a=obj1.getnumero1();
       b=obj1.getnumero2();
        System.out.print("Los valores de las variablesa a es:"+a+" y b es :"+b+"");
        System.out.println("");
        System.out.println("Suma:"+obj1.suma());
    }
    
}
