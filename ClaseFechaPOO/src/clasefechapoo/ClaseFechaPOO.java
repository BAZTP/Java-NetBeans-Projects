/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package clasefechapoo;
import java.util.Calendar;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 *
 * @author alumnos
 */
public class ClaseFechaPOO {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
       DateFormat formateador= new SimpleDateFormat("dd/mm/yyyy");
        try {
            // convierte un String en formato fecha en una fecha real
            Date fecha1= formateador.parse("01/12/2022");
            Date fecha2= formateador.parse("04/02/2000");
            // creamos un calendario
            Calendar calendario= new GregorianCalendar();
            Calendar calendario2= new GregorianCalendar();
            //hacemos calculos sobre el calendario
            calendario.setTime(fecha1);
            calendario.add(Calendar.DATE,0);
            calendario2.setTime(fecha2);
            calendario2.add(Calendar.DATE,0);
            
            //usamos el formateador y volvemos a mostrar la fecha
            System.out.println(formateador.format(calendario.getTime()));
             System.out.println(formateador.format(calendario2.getTime()));
             boolean df=fecha1.after(fecha2);
             System.out.println(df);
             boolean df2=fecha1.after(fecha2);
             System.out.println(df2);
        } catch (ParseException e) {
            e.printStackTrace();
        }
    }
}
