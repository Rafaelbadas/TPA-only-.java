
package exerciciosswitchcase5;

import javax.swing.JOptionPane;


public class Exerciciosswitchcase5 {

    
    public static void main(String[] args) {
    int dia=Integer.parseInt(JOptionPane.showInputDialog("Insira um dia de 1 à 30 (respresentado no mês de abril de 2018) : "));
    
    switch(dia){
        case 1:case 8:case 15:case 22:case 29:
        JOptionPane.showMessageDialog(null, "Domingo","Dia",JOptionPane.INFORMATION_MESSAGE);
        break;
        case 2:case 9:case 16:case 23:case 30:
        JOptionPane.showMessageDialog(null, "Segunda","Dia",JOptionPane.INFORMATION_MESSAGE);
        break;
        case 3:case 10:case 17:case 24:
        JOptionPane.showMessageDialog(null, "Terça","Dia",JOptionPane.INFORMATION_MESSAGE);
        break;
        case 4:case 11:case 18:case 25:
        JOptionPane.showMessageDialog(null, "Quarta","Dia",JOptionPane.INFORMATION_MESSAGE);
        break;
        case 5:case 12:case 19:case 26:
        JOptionPane.showMessageDialog(null, "Quinta","Dia",JOptionPane.INFORMATION_MESSAGE);       
        break;
        case 6:case 13:case 20:case 27:
        JOptionPane.showMessageDialog(null, "Sexta","Dia",JOptionPane.INFORMATION_MESSAGE);
        break;
        case 7:case 14:case 21:case 28:
        JOptionPane.showMessageDialog(null, "Sábado","Dia",JOptionPane.INFORMATION_MESSAGE);
        
        
        
        
    }
    }
    
}
