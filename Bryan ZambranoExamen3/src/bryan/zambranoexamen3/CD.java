/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bryan.zambranoexamen3;

/**
 *
 * @author alumnos
 */
public class CD extends Item{
   String  artist;
   int numberOfTracks;
    void CD(String title,int playingtime,String gotit,String commet,String artist,int numberOfTracks){
        this.title=title;
        this.playingtime=playingtime;
        this.gotit=gotit;
        this.commet=commet;
        this.artist=artist;
        this.numberOfTracks=numberOfTracks;
         
    }
      public String getArtist(String artist){
          return artist;
      }
       public void SetArtist(String artist){
           this.artist=artist;
       }
      
       public int getnumberOfTracks(int numberOfTracks){
          return numberOfTracks;
      }
        public void SetnumberOfTracks(int numberOfTracks){
            this.numberOfTracks=numberOfTracks;
        }
       
       
      public void PrintCD(){
         // System.out.println("Title: "+this.title+" Playingtime: "+this.playingtime+" Gotit: "+this.gotit+" Commet: "+this.commet+" Artist: "+this.artist+"  NumberOfTracks "+this.numberOfTracks);
          System.out.println("");
        //  System.out.println("Title:"+this.title);
          System.out.println("Playingtime:"+this.playingtime);
          System.out.println("Gotit:"+this.gotit);
          System.out.println("Commet:"+this.commet);
          System.out.println("Artist: "+this.artist);
          System.out.println("NumberOfTracks:"+this.numberOfTracks);
      }
}
