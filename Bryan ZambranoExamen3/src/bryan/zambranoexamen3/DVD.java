/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bryan.zambranoexamen3;

/**
 *
 * @author alumnos
 */
public class DVD extends Item{

    String director;

     void DVD(String title,int playingtime,String gotit,String commet,String director){
        this.title=title;
        this.playingtime=playingtime;
        this.gotit=gotit;
        this.commet=commet;
        this.director=director;
  
    } 
      public String getDirector(String director){
         return director;
     }
     public void SetDirector(String director){
         this.director=director;
     }
     public void PrintDVD(){
         System.out.println("");
          System.out.println("Title:"+this.title);
          System.out.println("Playingtime:"+this.playingtime);
          System.out.println("Gotit:"+this.gotit);
          System.out.println("Commet:"+this.commet);
    
          System.out.println("Director: "+this.director);
     }
}
