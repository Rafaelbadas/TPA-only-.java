package metodosmath;

 import java.lang.Math; 
import javax.swing.JOptionPane; 

 
 
 
 
 public class MetodosMath { 
public static void main(String args[]){ 
    // Arredonda nos. tipo double e float para seu próximo inteiro 
 
 double n1=5.2, n2=5.6, n3= -5.8; 
       JOptionPane.showMessageDialog(null, "Arredondamento PARA CIMA com o método ceil: " + 
        "\n "   + n1 + " = " + Math.ceil(n1) +  
        "  -  " + n2 + " = " + Math.ceil(n2) +  
        "  -  " + n3 + " = " + Math.ceil(n3)); 
     
    // Arredonda nos. tipo double e float para seu inteiro anterior 
    JOptionPane.showMessageDialog(null, "Arredondamento PARA BAIXO com o método floor: " +        "\n"    + n1 + " = " + Math.floor(n1) +  
        "  -  " + n2 + " = " + Math.floor(n2) +  
        "  -  " + n3 + " = " + Math.floor(n3)); 
 n1 = Math.ceil(n1); 
    
 JOptionPane.showMessageDialog(null, "n1 = : " + n1); 
     
    n1=5.2; 
    n2=5.6; 
    n3= -5.8;
    
         JOptionPane.showMessageDialog(null, "Método Math.round: " + "\n" + 1 + " = " + Math.round(n1)+  "\n" + n2 + " = " + Math.round(n2)+  "\n" + n3 + " = " + Math.round(n3)); 
     
 // Verifica o maior e menor no. entre dois nos. 
  // Pode ser comparado tipos de dados diferentes 
     
  JOptionPane.showMessageDialog(null, "Maior e menor entre DOIS nos. com o método max e min: " + "\n" + "Maior:  " + Math.max(n1, n2) + "\nMenor: " + Math.min(n1, n2)); 
    // Utilizando 3 números com Math.max 
 JOptionPane.showMessageDialog(null, "Maior de 3 números: " + "\n" + Math.max(n1,Math.max(n2, n3))); 
  // Método sqrt(), Realiza o cálculo da raiz quadrada, resultando um no. tipo double  
  int a = 9; 
  JOptionPane.showMessageDialog(null, "Raiz quadrada com o método sqrt: " + "\n" + Math.sqrt(a)+ "\n Não é possível calcular raiz quadrada de nº negativo"); 
 
 // Método pow() realiza a potênciação 
  JOptionPane.showMessageDialog(null, "Cálculo de potência com o método pow: " + "\n" + Math.pow(a,2)+ "\n Variável 'a '(9) elevada a 2"); 
    
   // Método random gera nos. aleatórios (tipod double) de 0.0 a 1.0 (1 nunca é sorteado) 
  // ex. * 100 seria de 0 a 99, o no. 100 nunca será¡ sorteado) 
  // colocando int na frente, é convertido em no. inteiro 
   
  JOptionPane.showMessageDialog(null, "Método random " + "\n" + (int)(Math.random() * 0+1)); 
}}
