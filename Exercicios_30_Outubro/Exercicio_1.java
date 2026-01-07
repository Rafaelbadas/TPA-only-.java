
package exercicios_30_outubro;
import javax.swing.JOptionPane;

public class Exercicio_1 {

    
    public static void main(String[] args) {
   
        int total=0;
        int maior=0;
        int menor=10;

        
        for(int i=1;i<=41; i++){
            
            int nota=(int) (Math.random()*11);
            total+=nota;
            
             maior=Math.max(maior,nota);
             menor=Math.min(menor, nota);
             
             
             
        }
        int mediaClasse=total/40;
        JOptionPane.showMessageDialog(null, "Maior média= "+maior+"\n"+
                 "Menor Média= "+menor+"\nMédia da Classe= "+mediaClasse);
        
        
    }
    
}
