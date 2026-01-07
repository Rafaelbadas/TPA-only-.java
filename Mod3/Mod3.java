
package mod3;

import javax.swing.JOptionPane;


public class Mod3 {

  
    public static void main(String[] args) {
        
        
        
        int cm=Integer.parseInt(JOptionPane.showInputDialog("Insira um número em Centímetros: "));
        int km= cm / 1000;
        int m= cm % 1000 /100;
        int cent= cm% 100;
        JOptionPane.showMessageDialog(null,"KM: "+ km+
                "\nM: "+m+
                "\nCM: "+ cent);
          
                
        
            
        
    
       
    }
    
}
