/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bazt2;

/**
 *
 * @author Bryan Zambrano
 */
public class Equipos extends Futbol {
     private String equip;
     private int p1,p2,p3,p4,p5,p6,p7,p8;
   public Equipos(String a,String equip,int p1,int p2,int p3,int p4,int p5,int p6,int p7,int p8){
     super(a);  
       this.equip=equip;
       this.p1=p1;
       this.p2=p2;
       this.p3=p3;
       this.p4=p4;
       this.p5=p5;
       this.p6=p6;
       this.p7=p7;
       this.p8=p8;
       
   }
    String getEquip(){
       return this.equip;
   }
    public int getP1(){
        return this.p1;
    } 
    public int getP2(){
        return this.p2;
    } 
    public int getP3(){
        return this.p3;
    } 
    public int getP4(){
        return this.p4;
    } 
    public int getP5(){
        return this.p5;
    } 
    public int getP6(){
        return this.p6;
    } 
    public int getP7(){
        return this.p7;
    } 
    public int getP8(){
        return this.p8;
    } 
     public String getAtributos(){
        return super.getAtributos()+"|"+this.equip+"    |  "+this.p1+"|"+this.p2+"  |"+this.p3+"  |"+this.p4+"  |"+this.p5+"  |"+this.p6+"  |"+this.p7+"  |"+this.p8;
     }
}
