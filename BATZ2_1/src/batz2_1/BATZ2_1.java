/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package batz2_1;

/**
 *
 * @author Bryan Zambrano
 */
public class BATZ2_1 {

    /**
     * @param args the command line arguments
     */
   private String equipo;
   private int pj;
   private int pg;
   private int pe;
   private int pp;
   private int gf;
   private int gc;
   private int dfg;
   private int pts;
    public BATZ2_1(String equipo,int pj,int pg,int pe,int pp,int gf,int gc,int dfg,int pts){
       
        this.equipo=equipo;
        this.pj=pj;
        this.pg=pg;
        this.pe=pe;
        this.pp=pp;
        this.gf=gf;
        this.gc=gc;
        this.dfg=dfg;
        this.pts=pts;
    }
    
      public static void imprimir(BATZ2_1[] array){
       for(int i=0; i<array.length; i++){
           System.out.println((i+1) +" |" + array[i].equipo +"| " + array[i].pj + "| " + array[i].pg + "| " + array[i].pe + "| " + array[i].pp + "| " + array[i].gf + "| " + array[i].gc + "| " + array[i].dfg + "| " + array[i].pts);
       }
   }
    public static void main(String[] args) {
        // TODO code application logic here
         try{
           BATZ2_1 [] array= new BATZ2_1[19];
        array[0] = new BATZ2_1("Ind del valle   ", 10, 1, 5, 4, 7, 11, -4, 8);
        array[1] = new BATZ2_1("    Aucas       ", 10, 0, 3, 7, 5, 24,-9, 3);
        array[2] = new BATZ2_1("  U.Catolica    ", 19, 3, 6, 0, 8, 15, 13, 15);
        array[3] = new BATZ2_1("  LDU Quito     ", 15, 5, 3, 2, 9, 19, 10, 18);
        array[4] = new BATZ2_1("  Emelec        ", 10, 3, 3, 4, 9, 18, -1, 12);
        
        System.out.println("POS|    EQUIPO     |PJ |PG|PE|PP|GF|GC |DFG|PTS");
        imprimir(array);
        System.out.println("");
        }catch(Exception e){
     }
    }
   
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
