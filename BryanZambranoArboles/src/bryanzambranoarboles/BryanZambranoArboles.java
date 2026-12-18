/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bryanzambranoarboles;
import java.util.*;
class Node {
	int key, height;
	Node left, right;
	Node(int d) {
	  key = d;
	  height = 1;
	}
    }

 class BryanZambranoArboles {
        Node root;
        int cantidad;
        int altura;
	int height(Node N) {
		if (N == null)
			return 0;

		return N.height;
	}
	int max(int a, int b) {
		return (a > b) ? a : b;
	}
	Node rightRotate(Node y) {
		Node x = y.left;
		Node T2 = x.right;
		x.right = y;
		y.left = T2;
		y.height = max(height(y.left), height(y.right)) + 1;
		x.height = max(height(x.left), height(x.right)) + 1;
		return x;
	}
	Node leftRotate(Node x) {
		Node y = x.right;
		Node T2 = y.left;
		y.left = x;
		x.right = T2;
		x.height = max(height(x.left), height(x.right)) + 1;
		y.height = max(height(y.left), height(y.right)) + 1;
		return y;
	}
	int getBalance(Node N) {
		if (N == null)
			return 0;

		return height(N.left) - height(N.right);
	}

	Node insert(Node node, int key) {
		if (node == null)
			return (new Node(key));
		if (key < node.key)
			node.left = insert(node.left, key);
		else if (key > node.key)
			node.right = insert(node.right, key);
		else 
			return node;
		node.height = 1 + max(height(node.left),height(node.right));
		int balance = getBalance(node);
		if (balance > 1 && key < node.left.key)
	        return rightRotate(node);
		if (balance < -1 && key > node.right.key)
                return leftRotate(node);
		if (balance > 1 && key > node.left.key) {
			node.left = leftRotate(node.left);
			return rightRotate(node);
		}
		if (balance < -1 && key < node.right.key) {
			node.right = rightRotate(node.right);
			return leftRotate(node);
		}
		return node;
	}
	void preOrder(Node node) {
		if (node != null) {
		   System.out.print(node.key + " ");
		   preOrder(node.left);
		   preOrder(node.right);
		}
	}
        void InOrder(Node node){
        //Nodo reco=raiz;
        if(node!=null){
            InOrder(node.left);
            System.out.print(node.key +" ");
            InOrder(node.right);
        }
        }
        void InPos(Node reco){
        //Nodo reco=raiz;
        if(reco!=null){
            InPos(reco.left);
            InPos(reco.right);
            System.out.print(reco.key +" ");   
        }
        }
        private void cantidadNodos(Node reco){
        if(reco!=null){
            cantidad++;
            cantidadNodos(reco.left);
            cantidadNodos(reco.right);
        }
        }
    
    public int cantidadNodos(){
        cantidad=0;
        cantidadNodos(root);
        return cantidad;
    }
    
    private void retornaAltura(Node reco, int nivel){
        if(reco!=null){
            retornaAltura(reco.left, nivel+1);
            if(nivel>altura){
                altura=nivel;
            }
            retornaAltura(reco.right,nivel+1);
        }
    }
    
    public int retornaAltura(){
        altura=0;
        retornaAltura(root,1);
        return altura;
    }
    //nodos hoja
    private void cantidadHojas(Node reco){
        if (reco!=null){
            if(reco.left==null && reco.right==null){
                cantidad++;
            }
            cantidadHojas(reco.left);
            cantidadHojas(reco.right);
            
        }
    }
    
    public int cantidadHojas(){
        cantidad=0;
        cantidadHojas(root);
        return cantidad;
    }
    
    //encontrar el nodo mayor
    public void nodoMayor(){
        if(root!=null){
            Node reco=root;
            while(reco.right!=null){
                reco=reco.right;
            }
            System.out.println("El nodo mayor del arbole es: "+reco.key);
        }
    }
    //encontrar el nodo menor
    
    public void nodoMenor(){
        if(root!=null){
            Node reco=root;
            while(reco.left!=null){
                reco=reco.left;
            }
            System.out.println("El nodo menor del arbole es: "+reco.key);
        }
    }
    //borrar elemento menor
    public void borrarMenor(){
        if(root!=null){
            if(root.left==null){
                root=root.right;
            }else{
                Node anterior=root;
                Node reco=root.left;
                while(reco.left!= null){
                    anterior=reco;
                    reco=reco.left;
                }
                anterior.left=reco.right;
            }
        }
    }
     int printGivenLevel(Node root,int level,int cantidadNivel){
        if(root==null){
            return cantidadNivel;
        }
        if(level== 1){
            System.out.println(root.key +"  ");
            cantidadNivel++;
        }else if(level>1){
            cantidadNivel=printGivenLevel(root.left,level ,cantidadNivel);
            cantidadNivel=printGivenLevel(root.right,level-1,cantidadNivel);
        }
        return cantidadNivel;
    }
    void printLevelOrden(){
        int h=height(root);
        int i;
        int cantidadNivel;
        for(i=1;i<=h;i++){
            cantidadNivel=0;
            System.out.print(i+".");
            cantidadNivel=printGivenLevel(root,i,cantidadNivel);
           System.out.println("Cantidad del nivel:"+cantidadNivel);
        }
    }
    public static void main(String[] args) {
        // TODO code application logic here
          int min = 1;
          int max = 5000;
          int numero=100;
          BryanZambranoArboles tree = new BryanZambranoArboles();
          ABB r=new ABB();
          int A[]=new int[numero];
          for(var i=0;i<numero;i++){
            A[i]=(int)Math.floor(Math.random()*(max-min+1)+min);
            System.out.println(i+1+"="+A[i]);
            tree.root=tree.insert(tree.root, A[i]);
            r.insertar(A[i]);
          }
           
          Scanner scan =new Scanner (System.in);
         System.out.println("ABB:");
         System.out.println("Recorrido Preorden");
         r.imprimePre();
         System.out.println("");
         System.out.println("Recorrido Inorden");
         r.imprimeIn();
         System.out.println("");
         System.out.println("Recorrido Postorden");
         r.imprimePos();
        System.out.println("");
        System.out.println("La cantidad de nodos del arbol es: "+r.cantidadNodos());
        System.out.println("La altura del arbol es: "+r.retornaAltura());
        System.out.println("La cantidad de hojas del arbol es: "+r.cantidadHojas());
        r.nodoMayor();
        r.nodoMenor();
        System.out.println("");
        for(int i=1;i<=5;i++){
            System.out.println("Ingrese el numero "+i+" ha buscar:");
            int n=scan.nextInt();
            r.buscar(n);
        }
       
        System.out.println("");
        System.out.println("Imprimir por niveles");
        tree.printLevelOrden();
         
         System.out.println("");
         System.out.println("AVL:");  
         System.out.println("Recorrido Preorden");
         tree.preOrder(tree.root);
         System.out.println("");
         System.out.println("Recorrido Inorden");
         tree.InOrder(tree.root);
         System.out.println("");
         System.out.println("Recorrido Postorden");
         tree.InPos(tree.root);
         System.out.println("");
         System.out.println("La cantidad de nodos del arbol es: "+tree.cantidadNodos());
         System.out.println("La altura del arbol es: "+tree.retornaAltura());
         System.out.println("La cantidad de hojas del arbol es: "+tree.cantidadHojas());
         tree.nodoMayor();
         tree.nodoMenor();
         
         
       
        
     }
    
}
