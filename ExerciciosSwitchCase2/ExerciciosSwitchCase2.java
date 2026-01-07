
package exerciciosswitchcase2;

import javax.swing.JOptionPane;


public class ExerciciosSwitchCase2 {

   
    public static void main(String[] args) {
         int codigo=Integer.parseInt(JOptionPane.showInputDialog("Passe o código do produto: "));
        switch(codigo){
            case 1: 
                JOptionPane.showMessageDialog(null, "Alimento não-perecível","Classificação",JOptionPane.INFORMATION_MESSAGE);
            break;
            case 2: case 3: case 4: 
                JOptionPane.showMessageDialog(null, "Alimento perecível","Classificação",JOptionPane.INFORMATION_MESSAGE);
            break;
            case 5: case 6: 
                JOptionPane.showMessageDialog(null, "Vestuário","Classificação",JOptionPane.INFORMATION_MESSAGE);
            break;
            case 7: 
                JOptionPane.showMessageDialog(null, "Higiene Pessoal","Classificação",JOptionPane.INFORMATION_MESSAGE);
            break;
            case 8: case 9: case 10: 
                JOptionPane.showMessageDialog(null, "Limpeza e Utensílios Domésticos ","Classificação",JOptionPane.INFORMATION_MESSAGE);
            break;
            default:
                JOptionPane.showMessageDialog(null, "Inválido ","Erro",JOptionPane.ERROR_MESSAGE);
                
            
                
            
        }
    }
    
}
