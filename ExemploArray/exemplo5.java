package exemploarray;


public class exemplo5 {

   
    public static void main(String[] args) {
        
        int A[] = new int[5];
        int B[] = new int[5];
        int C[] = new int[5];

        System.out.println("Vetor A:");
        for( int i = 0; i < 5; i++ ) {
                A[i] =(int)(Math.floor(Math.random() * 101));
                B[i] =(int)(Math.floor(Math.random() * 101));
                System.out.print(A[i] + " | ");
        }

        System.out.println();
        System.out.println("========================");



        System.out.println("Vetor B:");
        for( int i = 0; i < 5; i++ ) {
                System.out.print(B[i] + " | ");
        }

        System.out.println();
        System.out.println("========================");


      
        System.out.println("Vetor C:");
        for( int i = 0; i < 5; i++ ) {
            
                C[i]=A[i]+B[i];
                System.out.print(C[i] + " | ");
        }
	
        
        
      
        
        
        
        
        
        
        
        
        
        
        
        
        
        
    }}
    

