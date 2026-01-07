
package exemploarray;


public class exemplo4 {

   
    public static void main(String[] args) {
        
        int a[]=new int [5];
        int b[]=new int [5];
        int c[]=new int [10];
        System.out.println("\nVetor A:");
         for(int i=0;i<5;i++){
             
                a[i]=(int) (Math.floor(Math.random()*100));
                b[i]=(int) (Math.floor(Math.random()*100));
             
                System.out.print(a[i]+"-");
                
                
         }
         System.out.println("");
         
         
          System.out.println("\nVetor B:");
     
          for(int i=0;i<5;i++){
              
                System.out.print(b[i]+"-");
         }
          System.out.println("");
         
         
          System.out.println("\nVetor C:");
          
          
          for(int i=0;i<5;i++){
              
              c[i]=a[i];
              c[i+5]=b[i];
              
          }
       
          
          for(int i=0;i<10;i++){
              
              System.out.print(c[i]+"-");
              
          }
          
          
          
          
          
    }
    
}
