
public class exercicio1 {

    public static void main(String[] args) {

		int[] notas = new int[40];
		int cont = 0;
		int maiorq7 =0;
		double media = 0;
                
                
		for(int i=0; i<40;i++) {
			notas[i]=(int)(Math.random()*11);
			cont++;
			if(notas[i] >= 7) {
			maiorq7++;
			}
			media = media + notas[i];
		}
		media = media / 40;
		System.out.println("Média: " + media + "\nNotas maiores que 7: "  + maiorq7);
    }
    
}
