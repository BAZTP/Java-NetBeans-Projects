/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package formatofecha;

/**
 *
 * @author alumnos
 */
public class FormatoFecha {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        CambioFormatoFecha f=new CambioFormatoFecha(2,1,2014);
        System.out.println(f);
        f.setDia(20);
        f.setMes(12);
        f.setAnio(2015);
        System.out.println(f);
    }
    
}
