
package thiago_2;
import javax.swing.JOptionPane;

public class Thiago_2 {

    
    public static void main(String[] args) {
        int contMaior50=0;
        int contMenor50 = 0;
        int num;
        int soma=0;
    
      
        for(int i = 0;i<=19;i++){
            num = (int)(Math.random()*100)+1;
            soma+=num;
            
            if (num<50){
                
               
                contMenor50++;
            }else if(num>=50){
                
                
                contMaior50++;
            }
           
            
        }
         JOptionPane.showMessageDialog(null,"Menores que 50: "+ contMenor50+
                    
                    "\nMaiores que 50: " +contMaior50 +
                    "\nSoma: " + soma );
        
        
    }
    
}
