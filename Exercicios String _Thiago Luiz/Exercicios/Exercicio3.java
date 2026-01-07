
package exercicios;
import javax.swing.JOptionPane;

public class Exercicio3 {
            public static void main(String[] args) {
                String nome=JOptionPane.showInputDialog("Insira seu nome: ");
                String snome=JOptionPane.showInputDialog("Insira seu sobrenome: ");
                int quant1=nome.length();
                int quant2=snome.length();
                
                
                JOptionPane.showMessageDialog(null,nome+"\n"+quant1+" Caracteres" );
                JOptionPane.showMessageDialog(null,snome+"\n"+quant2+" Caracteres" );
    }
}
