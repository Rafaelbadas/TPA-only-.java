package exercicios.pkg16.de.outubro.thiago.luiz.rosa;
import javax.swing.JOptionPane;



public class Exercicio7 {
    public static void main(String[] args) {
        String frase=JOptionPane.showInputDialog("Insira uma frase: ");
        StringBuffer sb = new StringBuffer(frase);
        sb.reverse();
        JOptionPane.showMessageDialog(null, sb);
}}
