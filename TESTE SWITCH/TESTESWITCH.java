
package teste.pkgswitch;
import javax.swing.JOptionPane;


public class TESTESWITCH {

    
    public static void main(String[] args) {
       int num=Integer.parseInt(JOptionPane.showInputDialog("Insira um número de 1 a 7: "));
       switch(num){
           case 1:
               
               JOptionPane.showMessageDialog(null, "☔Domingo☔","Domingo",JOptionPane.INFORMATION_MESSAGE);
           break;
           case 2:
               JOptionPane.showMessageDialog(null, "☕Segunda☕");
           break;
           case 3:
               JOptionPane.showMessageDialog(null, "⛏Terça⛏");
           break;
           case 4:
               JOptionPane.showMessageDialog(null, "⚽Quarta⚽");
           break;
           case 5:
               JOptionPane.showMessageDialog(null, "⚠Quinta⚠");
           break;
           case 6:
               JOptionPane.showMessageDialog(null, "♥Sexta♥");
           break;
           case 7:
               JOptionPane.showMessageDialog(null, "♛Sábado♛");
           break;
           default:
                JOptionPane.showMessageDialog(null, "O caraio, é de 1 a 7, imbecil...");
               
       }
               
    }
    
}
