/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bryanzambranolistas;
/**
 *
 * @author alumnos
 */
public class Metodos {
   class nodo{
       double nota1,nota2,nota3;
       String name;
       double promedio;
       nodo sig;
   }
  private nodo raiz;
  public Metodos (){
      raiz=null;
  }
  public int amnodos(){
      int amount=0;
      nodo r=raiz;
      while(r!=null){
          r=r.sig;
          amount++;
      }
      return amount;
  }
  public void insertPosition(int pos,double nota1,double nota2,double nota3,String name){
      nodo idd=new nodo();
      idd.name=name;
      idd.nota1=nota1;
      idd.nota2=nota2;
      idd.nota3=nota3;
      if(pos==1){
          idd.sig=raiz;
          raiz=idd;
          
      }else{
          if(pos==amnodos()+1){
              if(raiz==null){
                  raiz=idd;
                  
              }else{
                  nodo r=raiz;
                  while(r.sig!=null){
                      r=r.sig;
                  }
                  r.sig=idd;
              }
          }else{
              nodo r=raiz;
              for(int i=1;i<pos-i;i++){
                  r=r.sig;
              }
              nodo siguiente=r.sig;
              r.sig=idd;
              idd.sig=siguiente;
          }
      } 
       
  }
  public void s(){
      nodo r=raiz;
      while(r!=null){
          System.out.println("Estudiante:"+r.name);
          System.out.println("Nota 1:"+r.nota1);
         System.out.println("Nota 2:"+r.nota2);
         System.out.println("Nota 3:"+r.nota3);
          System.out.println("Promedio"+r.promedio);
          r=r.sig;
        System.out.println("");
      }
  }
   public void promedio(){
    nodo r=raiz;
    while(r!=null){
      r.promedio=(r.nota1+r.nota2+r.nota3)/3;
       r=r.sig;
    }
   } 
    public double promediogeneral() {
    nodo r=raiz;
    double promediogeneral;
    double acum=0;
    while(r!=null){
         acum+=r.promedio;
         r=r.sig;
    }
    promediogeneral=acum/amnodos();
    return promediogeneral;
   }
}
