
package exerciciosfor1;

import javax.swing.JOptionPane;


public class ExerciciosFor1 {

   
    public static void main(String[] args) {
        // A)
		  for(int i=0; i<=100; i+=2) {
			  System.out.println(i);
		  }
		  
		  System.out.println("-----");
		  
		// B)
		  for(int i=1; i<=101; i+=2) {
			  System.out.println(i);
		  }
		  
		  System.out.println("-----");
				
		// C)
		  for(int i=100; i>=0; i-=2) {
			  System.out.println(i);
		  }
		  
		  System.out.println("-----");
		  	  
		// D)	  
		  for(int i=101; i>=0; i-=2) {
			  System.out.println(i);
		  }
		  
		  System.out.println("--------------------------------------");		  
				  
		// E)		  
		int x = Integer.parseInt(JOptionPane.showInputDialog("Digite o 1º número do intervalo"));		  
		int y = Integer.parseInt(JOptionPane.showInputDialog("Digite o 2º número do intervalo"));
		System.out.println("Os números no intervalo de " + x + " a " + y + " são:");
		for(int i=x+1; i<y; i++) {
			  System.out.print(i + "|");
		  }
		  
		  System.out.println();
		  System.out.println("--------------------------------------");
				  
		  
		// F)
		  System.out.println("Resultado:");
			for(int i=0; i<=20; i++) {
				  System.out.print((i*5) + "|");
			  }	  
    }
    
}
