
package exercicios;

import javax.swing.JOptionPane;

public class Exercicio6 {
    public static void main(String[] args) {
        String frase=JOptionPane.showInputDialog("Insira uma frase");
        String palavra=JOptionPane.showInputDialog("Insira a palavra para se localizar");
        
        JOptionPane.showMessageDialog(null, frase+"\n"+
                "posição da palavra: "+ frase.indexOf(palavra) );
        
        
        
        
    
}}
