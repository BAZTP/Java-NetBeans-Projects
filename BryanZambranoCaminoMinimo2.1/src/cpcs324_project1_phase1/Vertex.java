/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cpcs324_project1_phase1;
import java.util.LinkedList;
/**
 *
 * @author Bryan Zambrano
 */
public class Vertex {
 /**
     * label of vertex 
     */
    int label;
    /**
     * boolean to determine if the vertex is visited or not 
     */
    boolean isVisited;
    /**
     * to indicate the edges of vertex of adjacency list
     */
    LinkedList<Edge> adjList; //each vertex 

  
    /**
     * empty constructor 
     */
    public Vertex() {
        adjList = new LinkedList<Edge>() ;
    }
    /**
     * 
     * @param label of a vertex
     */
    public Vertex(int label) {
        this.label = label;
        adjList = new LinkedList<Edge>() ;
       
    }   
}
