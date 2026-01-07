
package exercicios.pkg16.de.outubro.thiago.luiz.rosa;
import javax.swing.JOptionPane;


public class Exercicio1 {

    
    public static void main(String[] args) {
        
        String palavra=JOptionPane.showInputDialog("Insira uma palavra de pelo menos 4 letras: ");
        JOptionPane.showMessageDialog(null, palavra.substring(0,3));
        
    }
    
}
