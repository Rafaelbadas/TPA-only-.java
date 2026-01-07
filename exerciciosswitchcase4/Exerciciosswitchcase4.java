
package exerciciosswitchcase4;

import javax.swing.JOptionPane;


public class Exerciciosswitchcase4 {

   
    public static void main(String[] args) {
       
		double salario = Double.parseDouble(JOptionPane.showInputDialog("Digite o valor do salário"));
		String categoria = JOptionPane.showInputDialog("Entre com a categoria do funcionário");
		
		switch(categoria){
		
			case "I":
				salario *=  1.1;
			break;
			case "II":
				salario *= 1.15;
				break;
			case "III":
				salario *= 1.2;
			break;
			case "IV":
				salario *= 1.25;
			break;
			case "V":
				salario *= 1.3;
			break;
			default:
				salario *= 1.4;
			break;
		}
		
		JOptionPane.showMessageDialog(null,"Salário reajustado:  - " + salario);
		
    }
    
}
