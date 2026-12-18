/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bryanzambranoexamen3analisisalgoritmos;

/**
 *
 * @author Bryan Zambrano
 */
public class BryanZambranoExamen3AnalisisAlgoritmos {

    /**
     * @param args the command line arguments
     */
      public static void main(String[] args) {
        // TODO code application logic here
         Metodos t = new Metodos();
        t.vacia();
        t.encolar("Persona 1 Ticket 1");
        t.encolar("Persona 2 Ticket 2");
        t.encolar("Persona 3 Ticket 3");
        t.encolar("Persona 4 Ticket 4");
        t.encolar("Persona 5 Ticket 5");
        t.encolar("Persona 6 Ticket 6");
        t.encolar("Persona 7 Ticket 7");
        t.encolar("Persona 8 Ticket 8");
        t.encolar("Persona 9 Ticket 9");
        t.encolar("Persona 10 Ticket 10");
        
        System.out.println("Venta de tickets: ");
        t.imprimir();
        t.desencolar();
        t.imprimir();
        t.desencolar();
        t.imprimir();
        t.desencolar();
        t.imprimir();
        t.desencolar();
        t.imprimir();
        t.desencolar();
        t.imprimir();
        t.desencolar();
        t.imprimir();
        t.desencolar();
        t.imprimir();
        t.desencolar();
        t.imprimir();
        t.desencolar();
        t.imprimir();
        t.desencolar();
        
        System.out.println("Tiempo estimado de espera:");
        int time=0;
        int timeSal;
        int persona=1;
        int personasAten=0;
        Cola co=new Cola();
        co.encolar(time);
        
        do{
            timeSal=time+(int)Math.floor(Math.random()*(4-2+1)+2);
            if(timeSal<100){
                co.desencolar();
                personasAten++;
            }
            persona++;
            time+=(int)Math.floor(Math.random()*(3-2+1)+2);
            if(time<200)
                co.encolar(time);
        }while(time<200);
        
        int minutos;
        int horas;
        if(!co.vacia()){
            horas=(int)(co.getllegada()/60);
            minutos=co.getllegada()%60;
            System.out.println("Hora : "+horas+":"+minutos);
        }
    }
    
}
