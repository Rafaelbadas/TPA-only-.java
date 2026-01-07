
package exerciciosswitchcase6;

import javax.swing.JOptionPane;


public class Exerciciosswitchcase6 {

    
    public static void main(String[] args) {
        
        String setor = JOptionPane.showInputDialog("Entre com o setor do produto");
		double valor = Double.parseDouble(JOptionPane.showInputDialog("Digite o valor do produto"));
		
		switch(setor){
		
			case "roupas":
				valor *=  1.1;
			break;
			case "cozinha":
				valor *= 1.25;
				break;
			case "eletrodomésticos":
				valor *= 1.22;
			break;
			case "eletrônicos":
				valor *= 1.18;
			break;
			case "brinquedos":
				valor *= 1.32;
			break;
			case "casa, mesa e banho":
				valor *= 1.17;
			break;
			case "informática":
				valor *= 1.28;
			break;
			case "higiene":
				valor *= 1.14;
			break;
			default:
				valor *= 1.3;
			break;
		}
		
		JOptionPane.showMessageDialog(null,"Novo valor:  - " + valor);
       
    }
    
}
