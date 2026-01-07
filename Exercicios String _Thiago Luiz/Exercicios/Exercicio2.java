
package exercicios;
import javax.swing.JOptionPane;

public class Exercicio2 {
    
    
    
        public static void main(String[] args) {
            String texto1=JOptionPane.showInputDialog("INSIRA UM TEXTO EM LETRAS MAIÚSCULAS: ");
            JOptionPane.showMessageDialog(null, texto1.toLowerCase());
            
            
            String texto2=JOptionPane.showInputDialog("agora, insira em letras minúsculas: ");
            JOptionPane.showMessageDialog(null, texto2.toUpperCase());
            
            
        }
    
}
