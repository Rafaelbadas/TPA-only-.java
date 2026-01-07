
 package exemploarray;


public class ExemploArray {

    
    public static void main(String[] args) {
        
        double notas1[]=new double[20];
        double notas2[]=new double[20];
        String nome[]=new String[20];
        double media[]=new double[20];
        
        
         System.out.println("Nota 1"+"\tNota 2"+ "\tMédia");
        for(int i=0; i<20;i++){
            notas1[i]=(Math.floor(Math.random()*11));
            notas2[i]=(Math.floor(Math.random()*11));
            media[i]=(notas1[i]+notas2[i])/2;
            System.out.println(notas1[i] +"\t"+notas2[i]+"\t"+media[i]+" ");
        }
        
        
        
        
        
        
        
        
    }
    
}
