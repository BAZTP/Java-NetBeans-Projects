/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package treemain;

/**
 *
 * @author Bryan Zambrano
 */
public class TreeMain {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        TreeGen tree = new TreeGen();
		try{
			tree.insertTree(args[0]);
			tree.insertTree(args[1]);
			tree.insertTree(args[2]);
			tree.insertTree(args[3]);
			tree.printInOrder();

			System.out.println("MOMENTO DE ELIMINACION ");
			//tree.removeTree("1");
			

			//tree.printInOrder();	

	 	}catch (ExceptionTree e){}

    }
    
}
