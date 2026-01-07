
package exercicio2;

import javax.swing.JOptionPane;

public class Exercicio2 {

    
    public static void main(String[] args) {
        double num1=Double.parseDouble(JOptionPane.showInputDialog("Insira um número"));
        double num2=Double.parseDouble(JOptionPane.showInputDialog("Insira outro número"));
        double resultado=0;
        
        
        String[] options = {"+", "-", "x", ":"};
       
        int escolha = JOptionPane.showOptionDialog(null, "Selecione a operação",
                "Selecione",
                JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, options, options[0]);
        System.out.println(escolha);
        
        switch(escolha){
            case 0:
                resultado=num1+num2;
            break;
            
            case 1:
                resultado=num1-num2;
            break;
            
            case 2:
                resultado=num1*num2;
            break;
            
            case 3:
                resultado=num1/num2;
            break;
            
            
        }
        
       JOptionPane.showMessageDialog(null, "Resultado= "+resultado,"Resultado",JOptionPane.INFORMATION_MESSAGE);
        
        
        
    }
    
}
