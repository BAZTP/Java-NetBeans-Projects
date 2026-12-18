/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practica3clasedate;
import java.util.Date;

/**
 *
 * @author Danny
 */
public class Practica3ClaseDate {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Date fecha=new Date(122, 11, 30, 4, 29, 31);
        Date fecha2=new Date(122, 11, 30, 4, 34, 25);
        
        System.out.println(fecha);
        System.out.println(fecha2);
        
        boolean a=fecha.after(fecha2);
        boolean b=fecha.before(fecha2);
        System.out.println(a);
        System.out.println(b);
        
        long c=fecha.getTime();
        System.out.println(c);
        
        c+=700000;
        fecha.setTime(c);
        System.out.println(fecha.getTime());
        System.out.println(fecha);
        
        int d=fecha.getDate();
        int e=fecha.getDay();
        int f=fecha.getHours();
        int g=fecha.getMinutes();
        int h=fecha.getMonth();
        int i=fecha.getSeconds();
        int j=fecha.getTimezoneOffset();
        int k=fecha.getYear();
        System.out.println("Dia: "+d);
        System.out.println("Dia de la semana: "+e);
        System.out.println("Hora: "+f);
        System.out.println("Minuto: "+g);
        System.out.println("Mes: "+h);
        System.out.println("Segundo: "+i);
        System.out.println("Desplazamiento horario: "+j);
        System.out.println("Año: "+(k+1900));
        
        String l=fecha2.toGMTString();
        System.out.println("hora: "+l);
    }
    
}
