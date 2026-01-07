package exercicios_30_outubro;
import javax.swing.JOptionPane;
public class Exercicio_5 {
	public static void main(String [] args) {
		String denovo= "sim";
		do{
		int aleatorio = 0;
		int digitado = 0;
		int acert =0;
		String premio = "";
		String digitados ="";
		String sorteados ="";
		for(int i=1;i<=6;i++) {
			aleatorio = (int)(Math.random()*61);
			digitado = Integer.parseInt(JOptionPane.showInputDialog("Digite aqui o seu número de aposta (até 60) : "));
			if(digitado == aleatorio) {
				acert++;
			}
			digitados += digitado + "\n";
			sorteados += aleatorio + "\n";
		}
		if(acert < 4) {
			premio = "Nenhum";
			JOptionPane.showMessageDialog(null, "Números sorteados : " + sorteados+
					"\nNúmeros digitados : " + digitados +
					"\nAcertos : " + acert +
					"\nPrêmio : " + premio);
		}else if(acert == 4) {
			premio = "Quadra";
			JOptionPane.showMessageDialog(null, "Números sorteados : " + sorteados+
					"\nNúmeros digitados : " + digitados +
					"\nAcertos : " + acert +
					"\nPrêmio : " + premio);
		}else if(acert == 5) {
			premio = "Quina";
			JOptionPane.showMessageDialog(null, "Números sorteados : " + sorteados+
					"\nNúmeros digitados : " + digitados +
					"\nAcertos : " + acert +
					"\nPrêmio : " + premio);
		}else{
			premio = "Mega-Sena";
			JOptionPane.showMessageDialog(null, "Números sorteados : " + sorteados+
					"\nNúmeros digitados : " + digitados +
					"\nAcertos : " + acert +
					"\nPrêmio : " + premio);
			}
		denovo = JOptionPane.showInputDialog("Denovo ? Sim para continuar, não para sair.");
		}while(denovo.equalsIgnoreCase("sim"));
	}
}
