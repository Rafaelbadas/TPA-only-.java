
package exerciciosfor2_4;

import javax.swing.JOptionPane;


public class ExerciciosFor2_4 {

    
    public static void main(String[] args) {
        int contMaior50=0;
        int contMenor50 = 0;
        int num;
        int somaMenor=0;
        int somaMaior=0;
      
        for(int i = 0;i<=20;i++){
            num = (int)(Math.random()*101);
            
            if (num<50){
                
                somaMenor=num+ 
                contMenor50++;
            }else if(num>=50){
                
                somaMaior=num+ 
                contMaior50++;
            }
           
            
        }
         JOptionPane.showMessageDialog(null,"Menores que 50: "+ contMenor50+
                    "\nSoma: "+somaMenor+ 
                    "\nMaiores que 50: " +contMaior50 +
                    "\nSoma: " + somaMaior );
        
        
        
        
        
        
        
        
        
        
        
        
    }
    
}
