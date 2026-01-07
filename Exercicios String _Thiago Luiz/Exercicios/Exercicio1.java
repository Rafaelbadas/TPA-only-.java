
package exercicios;
import javax.swing.JOptionPane;


public class Exercicio1 {

    
    public static void main(String[] args) {
        
        String texto=JOptionPane.showInputDialog("Insira um texto");
        int tamanho = texto.length();
        JOptionPane.showMessageDialog(null, "Seu texto possui: "+tamanho+" caracteres, contando os espaços.");
        
       
    }
    
}
