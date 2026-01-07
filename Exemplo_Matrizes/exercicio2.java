
import javax.swing.JOptionPane;


public class exercicio2 {

    
    public static void main(String[] args) {
        int matriz[][]=new int[10][10];
        int matriz2 = 0;
        int num=Integer.parseInt(JOptionPane.showInputDialog("Insira um número para ver se ele está na matriz: "));
        
        
       
         System.out.println("\tMatriz");
        for(int i=0;i<10;i++){
           
            System.out.println("________________________________________");
            
            for(int j=0;j<10;j++){
                matriz[i][j]=(int)(Math.random()*101); 
                System.out.print("|"+matriz[i][j]+"|");
                
               
            }
            System.out.println("");
        }
        
        if(num=matriz){
            JOptionPane.showMessageDialog(null, "Não Tem");
        }else{
            
            JOptionPane.showMessageDialog(null, "TEM");
            
        }
        
      
    }
    
}
