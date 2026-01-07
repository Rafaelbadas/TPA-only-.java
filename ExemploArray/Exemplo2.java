package exemploarray;

import java.util.Random;

import javax.swing.JOptionPane;

public class Exemplo2 {

	public static void main(String[] args) {

//Exemplo Vetor
		double nota1[] = new double[20];
		double nota2[] = new double[20];
		double media[] = new double[20];
                double maiormedia = 0;
                double menormedia = 0;

		// Início dos nomes aleatórios
		int quantidade = Integer.parseInt(JOptionPane.showInputDialog("Quantos nomes deseja gerar?"));
		String nome [] = new String[quantidade]; 
		String letras = "ABCDEFGHIJKLMNOPQRSTUVYWXZ";
		Random random = new Random();
        
		int index = -1;
		for( int i = 0; i < quantidade; i++ ) {
		    index = random.nextInt( 19 ); // Quantidade de letras usadas para gerar o nome randômico
		    nome[i] = letras.substring( index, index + 5 ); // 5 é a quantidade de letras de cada nome
		//    System.out.println((i+1) + "º - " +  nome[i] );
		}
		
		// fim dos nomes aleatórios
		
		
		
		
		System.out.println("Nome: " + "\tNota 1" +"\tNota 2" + "\tMedia");
		for (int i=0; i<20; i++) {
			nota1[i] = (Math.floor(Math.random() * 11));
			nota2[i] = (Math.floor(Math.random() * 11));
			media[i] = (nota1[i] + nota2[i]) / 2;
                        maiormedia=Math.max(9, media[i]);
                        menormedia=Math.min(0, media[i]);
			System.out.println(nome[i] + "\t" + nota1[i] + "\t" + nota2[i] + "\t" + media[i]);
                        
		}
		
		System.out.println("Maior Média: "+maiormedia+
                        "\nMenor Média: "+menormedia);
		
		
		
		
		
		
		
		
		
		
		

	

}}
