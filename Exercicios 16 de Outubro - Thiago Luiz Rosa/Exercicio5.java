package exercicios.pkg16.de.outubro.thiago.luiz.rosa;
import javax.swing.JOptionPane;



public class Exercicio5 {
    public static void main(String[] args) {
        String frase=JOptionPane.showInputDialog("Insira uma frase: ");
        
        String palavra=JOptionPane.showInputDialog("Selecione uma palavra da frase");
        
        String letra=JOptionPane.showInputDialog("Selecione uma letra");
        
        boolean contem=frase.contains(palavra);
        
       
        if (contem=true) {
            
            JOptionPane.showMessageDialog(null, palavra+"   "+palavra.indexOf(letra));
            
            
            
            
        }
        
        

      
        
        
        
        
        
    }
}
