package exercicios.pkg16.de.outubro.thiago.luiz.rosa;
import javax.swing.JOptionPane;




    

public class Exercicio6 {
    public static void main(String[] args) {
        	String palavra = JOptionPane.showInputDialog("Digite uma palavra: ");
		String linha ="";
                String espaco="  ";
		int i =0;
	     int qtd = palavra.length();
                
	        for(i=0;i<palavra.length();i++) {
                    espaco+="   ";
	           linha += palavra.charAt(i) + "\n" + espaco;
                   
	        	JOptionPane.showMessageDialog(null, linha + "\n  ");
	        }
    
}}
