/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package listasedd;
import java.util.*;

/**
 *
 * @author Bryan Zambrano
 */
public class ListasEDD {
Scanner Ingrese2=new Scanner(System.in); 

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        ListasEDD Ingrese=new ListasEDD();
        String[] nombre=new String[3];
        List<Integer> list = new ArrayList();        
        list.add(5);
        list.add(9);
        list.add(8);
        list.add(4);
        list.add(3); 
        List<Integer> list2 = new ArrayList();
        list2.add(8);
        list2.add(4);
        list2.add(3);
        list2.add(4);
        list2.add(8);
        List<Integer> list3 = new ArrayList();
        list3.add(9);
        list3.add(9);
        list3.add(2);
        list3.add(3);
        list3.add(1);
        System.out.println("Ingrese el nombre de los estudiantes:");
        Ingrese.enterStrings(nombre); 
        //Estudiante 1
        int sum = 0;
        double n=0;
        for (int i = 0; i < list.size(); i++)
        sum += list.get(i);
       System.out.println("Suma del estudiante 1: " + sum);
       for(int i=0;i<list.size();i++)
       {
         n+=Double.parseDouble(list.get(i).toString());
       }
       System.out.println("Promedio del estudiante 1="+n/list.size());
       //Estudiante 2
        int sum2 = 0;
        double n2=0;
        for (int i = 0; i < list2.size(); i++)
        sum2 += list2.get(i);
       System.out.println("Suma del estudiante 2: " + sum2);
       for(int i=0;i<list2.size();i++)
       {
         n2+=Double.parseDouble(list2.get(i).toString());
       }
       System.out.println("Promedio del estudiante 2="+n2/list2.size());
       //Estudiante 3
       int sum3 = 0;
        double n3=0;
        for (int i = 0; i < list3.size(); i++)
        sum3 += list3.get(i);
       System.out.println("Suma del estudiante 2: " + sum3);
       for(int i=0;i<list3.size();i++)
       {
         n3+=Double.parseDouble(list3.get(i).toString());
       }
       System.out.println("Promedio del estudiante 2="+n3/list3.size());
      //Promedio General
       double sumatotal1=0,promedio;
        sumatotal1=(double) (n/list.size()+n2/list2.size()+n3/list2.size());
        promedio=sumatotal1/3;
        System.out.println("Promedio general: "+promedio);
    }
    public void enterStrings (String[]vector){
        for(int i=0;i<vector.length;i++)
        {
            System.out.println("Ingrese el nombre:"+(i+1));
            vector[i]=Ingrese2.nextLine();
        }
    }
}

