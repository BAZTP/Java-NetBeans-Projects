/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bryan.zambranoexamen3;

/**
 *
 * @author alumnos
 */
abstract class Item {
    String title;
    int playingtime;
    String gotit;
    String commet;
    String Own;
    
     void Item(String title,int playingtime,String gotit,String commet,String Own){
        this.title=title;
        this.playingtime=playingtime;
        this.gotit=gotit;
        this.commet=commet;
        this.Own=Own;
         
    }
     public String getCommet(String commet){
         return  commet;
     }
     public void SetComment(String commet){
         this.commet=commet;
     }
    public String getOwn(String Own){
        return Own;
    }
     public void SetOwn(String Own){
         this.Own=Own;
     }
     public void PrintItem(){
        
          System.out.println("Title:"+this.title);
          System.out.println("Playingtime:"+this.playingtime);
          System.out.println("Gotit:"+this.gotit);
          System.out.println("Commet:"+this.commet);
          System.out.println("Own:"+this.Own);
     }
    

    
             
    
}
