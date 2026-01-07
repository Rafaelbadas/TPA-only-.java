
package teste.mod;

import javax.swing.JOptionPane;


public class TesteMod {

   
    public static void main(String[] args) {
        int num = Integer.parseInt(JOptionPane.showInputDialog("Insira um Número"));
        int a= num%2;
        if(a==0)
            JOptionPane.showMessageDialog(null, "Par");
        else{
          JOptionPane.showMessageDialog(null, "Ímpar");  
        }
                
        
       
 
    }
    
}
