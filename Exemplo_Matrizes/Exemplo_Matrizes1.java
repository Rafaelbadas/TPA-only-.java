
public class Exemplo_Matrizes1 {


    public static void main(String[] args) {
        //                L e C                     Linha x Colunas
        int a[][]=new int[3][4];
        int b[][]=new int[3][4];
        int c[][]=new int[3][4];
        
         System.out.println("\tMatriz A");
        for(int i=0;i<3;i++){
           
            System.out.println("____________");
            
            for(int j=0;j<4;j++){
                a[i][j]=(int)(Math.random()*11); 
                System.out.print("|"+a[i][j]+"|");
               
            }
            System.out.println("");
            
        }
        System.out.println("____________");
        System.out.println("\tMatriz B");
        
        
        System.out.println();
        
         for(int i=0;i<3;i++){
            System.out.println("________________");
            
            for(int j=0;j<4;j++){
                b[i][j]=(int)(Math.random()*11); 
                System.out.print("|"+b[i][j]*5+"|");
            }
            System.out.println("");
            
        }
        System.out.println("________________");
        
        
        System.out.println("\tMatriz C  (A x B)");
        
        
        System.out.println();
        
         for(int i=0;i<3;i++){
            System.out.println("________________");
            
            for(int j=0;j<4;j++){
                c[i][j]=a[i][j]*b[i][j]; 
                System.out.print("|"+c[i][j]*5+"|");
            }
            System.out.println("");
            
        }
        System.out.println("________________");
    }
    
}
