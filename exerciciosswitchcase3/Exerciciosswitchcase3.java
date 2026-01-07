
package exerciciosswitchcase3;

import javax.swing.JOptionPane;


public class Exerciciosswitchcase3 {

    
    public static void main(String[] args) {
        String time = "";
        time = JOptionPane.showInputDialog("Coloque o nome do time: ");
        switch(time){
            
            case "São Paulo":
                JOptionPane.showMessageDialog(null, "Paulista","Estado",JOptionPane.INFORMATION_MESSAGE);
            break;
            case "Fluminense":
                JOptionPane.showMessageDialog(null, "Carioca","Estado",JOptionPane.INFORMATION_MESSAGE);
            break;
            case "Cruzeiro":
                JOptionPane.showMessageDialog(null, "Mineiro","Estado",JOptionPane.INFORMATION_MESSAGE);
            break;
            case "Gremio":
                JOptionPane.showMessageDialog(null, "Gaúcho","Estado",JOptionPane.INFORMATION_MESSAGE);
            break;
            case "Atlético":
                JOptionPane.showMessageDialog(null, "Bahiano","Estado",JOptionPane.INFORMATION_MESSAGE);
            break;
            case "Goiás":
                JOptionPane.showMessageDialog(null, "Goiano","Estado",JOptionPane.INFORMATION_MESSAGE);
            break;
            case "Ceará":
                JOptionPane.showMessageDialog(null, "Cearense","Estado",JOptionPane.INFORMATION_MESSAGE);
            break;
            default:
                JOptionPane.showMessageDialog(null, "Outro Estado","Estado",JOptionPane.INFORMATION_MESSAGE);
                
            
                
        
        }
        

    }
    
}
