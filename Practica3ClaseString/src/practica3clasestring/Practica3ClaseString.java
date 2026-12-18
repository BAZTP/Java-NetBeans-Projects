/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practica3clasestring;

/**
 *
 * @author Danny
 */
public class Practica3ClaseString {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        String a="Universidad UTE";
        String x="Universidad UTE";
        System.out.println(a);
        char b=a.charAt(5);
        System.out.println(b);
        int c=a.compareTo(x);
        System.out.println(c);
        String y=" Es la mejor del mundo";
        String d=a.concat(y);
        System.out.println(d);
        boolean e=a.contains("UTE");
        System.out.println(e);
        int f=a.indexOf("v");
        System.out.println(f);
        boolean g=a.isEmpty();
        System.out.println(g);
        String i=a.toUpperCase();
        System.out.println(i);
        String j=a.substring(12);
        System.out.println(j);
    }
}
