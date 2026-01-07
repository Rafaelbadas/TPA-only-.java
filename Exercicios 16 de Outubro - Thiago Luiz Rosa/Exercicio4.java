
package exercicios.pkg16.de.outubro.thiago.luiz.rosa;
import javax.swing.JOptionPane;




    

public class Exercicio4 {
    public static void main(String[] args) {
     String palavra=JOptionPane.showInputDialog("Insira uma palavra: ");
     int fim=palavra.length()-1;
     int a=0;
     JOptionPane.showMessageDialog(null,palavra.charAt(a)+"      "+palavra.substring(fim));
        
        
    }
}