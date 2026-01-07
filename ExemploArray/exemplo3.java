   package exemploarray;


   public class exemplo3 {


   public static void main(String[] args) {

   int a[]=new int [10];
   int b[]=new int [10];

   System.out.println("Vetor A: ");
   for(int i=0;i<10;i++){

       a[i]=(int)(Math.random()*101);
       b[i]=(int)(Math.random()*101);
       
       int aux= a[i];
       b[i]=aux;
       System.out.print(a[i]+"-");
   
   }
   System.out.println();
   System.out.println("Vetor B: ");

   for(int i=0;i<10;i++){

       System.out.print(b[i]+"-");
       
       
   }

   System.out.println("\n");
   

   


   }}
