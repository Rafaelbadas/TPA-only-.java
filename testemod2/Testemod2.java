
package testemod2;
import javax.swing.JOptionPane;

public class Testemod2 {

    
    public static void main(String[] args) {
        int gr=Integer.parseInt(JOptionPane.showInputDialog("Insira um número em Gramas: "));
        int ton= gr / 1000000;
        int kg= gr / 1000;
        int gra= gr% 1000;
        if(ton==0){
        JOptionPane.showMessageDialog(null,"Toneladas: "+ ton+
                "\n Kilogramas: "+ kg+
                "\n Gramas: " + gra );
        }else{
             JOptionPane.showMessageDialog(null,"Toneladas: "+ ton+
                "\n Kilogramas: "+ (kg%1000)+
                "\n Gramas: " + gra );
            
        }
    }
    
}
