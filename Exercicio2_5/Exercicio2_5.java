
package exercicio2_5;


public class Exercicio2_5 {

   
    public static void main(String[] args) {
        int a=1024;
        int b=1;
        
      for(int i=1;i<=1024;i*=2){
         System.out.println(b +"-"+ a);
         b*=2;
         a/=2;
      
      }
    }
    
}
