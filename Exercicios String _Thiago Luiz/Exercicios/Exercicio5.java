
package exercicios;

import javax.swing.JOptionPane;

public class Exercicio5 {
    public static void main(String[] args) {
        String nome=JOptionPane.showInputDialog("Insira seu nome: ");
        String letra = nome.substring(0,1);
        if (letra.equalsIgnoreCase("a")) {
             JOptionPane.showMessageDialog(null, "Inicia com vogal");
        }
        else if(letra.equalsIgnoreCase("e")){
            JOptionPane.showMessageDialog(null, "Inicia com vogal");
        }
        else if(letra.equalsIgnoreCase("i")){
            JOptionPane.showMessageDialog(null, "Inicia com vogal");
        }
        else if(letra.equalsIgnoreCase("o")){
            JOptionPane.showMessageDialog(null, "Inicia com vogal");
        }
        else if(letra.equalsIgnoreCase("u")){
            JOptionPane.showMessageDialog(null, "Inicia com vogal");
        }
        else{
            JOptionPane.showMessageDialog(null, "Inicia com consoante");
        }
        
            
  
        
}}
