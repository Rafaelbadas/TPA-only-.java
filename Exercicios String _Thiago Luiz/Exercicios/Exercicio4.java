
package exercicios;

import javax.swing.JOptionPane;

public class Exercicio4 {
    public static void main(String[] args) {
        
        String frase=JOptionPane.showInputDialog("Insira uma frase: ");
        String replace=JOptionPane.showInputDialog("Escolha uma palavra para ser substituida: ");
        String replace2=JOptionPane.showInputDialog("Escolha uma palavra para substituir: ");
        
        JOptionPane.showMessageDialog(null, frase.replace(replace, replace2));
        
            
    
}}
