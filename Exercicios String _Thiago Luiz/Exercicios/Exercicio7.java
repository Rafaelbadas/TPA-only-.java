
package exercicios;
// Teste.java
import javax.swing.JOptionPane;
public class Exercicio7 { 

  public static String reverse (String o) { 
    String temporaria = ""; 
    for (int i = o.length() - 1; i >= 0; i--) 
      temporaria += o.charAt(i); 
    return temporaria; 
  } 


  public static void main(String[] args) { 
    String linguagem = JOptionPane.showInputDialog("Insira a frase a ser Invertido");
    JOptionPane.showMessageDialog(null, Exercicio7.reverse(linguagem),"Inverte",1); 
  } 
} 