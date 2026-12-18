/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio3ProgramacionOrientadaObjetos;
import java.util.*;
/**
 *
 * @author Bryan Zambrano
 */
public class Metodos {
   public static void cajaTextoForMetodo1(int j){
       float aprovados=0,reprovados=0;
        int vaprovados=0,vreprovados=0;
        float Notas;
        Scanner Scan=new Scanner(System.in);
        for(int i=1;i<=j;i++){
            System.out.println("Ingrese las notas:"+i);
            Notas=Scan.nextFloat();
            if(Notas>=8){
                aprovados+=Notas;
                vaprovados++;
            }else{
                reprovados+=Notas;
                vreprovados++;
            }
        }
        float  promedioAprovados,promedioReprovados;
        if(vaprovados!=0){
            promedioAprovados=aprovados/vaprovados;
            System.out.println("El promedio de los aprovados es:"+promedioAprovados);
        }else{
            System.out.println("No hay Aprovados");
        }
        if(vreprovados!=0){
            promedioReprovados=reprovados/vreprovados;
            System.out.println("El promedio de los aprovados es:"+promedioReprovados);
        }else{
            System.out.println("No hay Reprovados");
        }
    }
     
    public static void cajaTextoDoWhileMetodo2(int j){
        float aprovados=0,reprovados=0;
        int vaprovados=0,vreprovados=0,i=1;
        float Notas;
        Scanner Scan=new Scanner(System.in);
        do{
            System.out.println("Ingrese las notas"+i);
            Notas=Scan.nextFloat();
            if(Notas>=8){
                aprovados+=Notas;
                vaprovados++;
            }else{
                reprovados+=Notas;
                vreprovados++;
            }
            i++;
        }while(i<=j);
        float  promedioAprovados,promedioReprovados;
        if(vaprovados!=0){
            promedioAprovados=aprovados/vaprovados;
            System.out.println("El promedio de los aprovados es:"+promedioAprovados);
        }else{
            System.out.println("No hay Aprovados");
        }
        if(vreprovados!=0){
            promedioReprovados=reprovados/vreprovados;
            System.out.println("El promedio de los aprovados es:"+promedioReprovados);
        }else{
            System.out.println("No hay Reprovados");
        }
       
    }
    public static void cajaTextoWhileMetodo3(int j){
        float aprovados=0,reprovados=0;
        int vaprovados=0,vreprovados=0,i=1;
        float Notas;
        Scanner Scan=new Scanner(System.in);
        while(i<=j){
            System.out.println("Ingrese las notas"+i);
            Notas=Scan.nextFloat();
            if(Notas>=8){
                aprovados+=Notas;
                vaprovados++;
            }else{
                reprovados+=Notas;
                vreprovados++;
            }
            i++;
        }
        float  promedioAprovados,promedioReprovados;
        if(vaprovados!=0){
            promedioAprovados=aprovados/vaprovados;
            System.out.println("El promedio de los aprovados es:"+promedioAprovados);
        }else{
            System.out.println("No hay Aprovados");
        }
        if(vreprovados!=0){
            promedioReprovados=reprovados/vreprovados;
            System.out.println("El promedio de los aprovados es:"+promedioReprovados);
        }else{
            System.out.println("No hay Reprovados");
        }
        
    }
 
}
