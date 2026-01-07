
package exercicios.pkg16.de.outubro.thiago.luiz.rosa;
import javax.swing.JOptionPane;




    

public class Exercicio3 {
    public static void main(String[] args) {
        	String palavra = JOptionPane.showInputDialog("Digite uma palavra: ");
		String linha ="";
		int i =0;
	     int qtd = palavra.length();

	        for(i=0;i<palavra.length();i++) {
	           linha += palavra.charAt(i) + "\n";
	        	JOptionPane.showMessageDialog(null,linha + "\n");
	        }
            
    }
}
