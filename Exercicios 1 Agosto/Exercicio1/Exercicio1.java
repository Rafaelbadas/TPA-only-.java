
package exercicio1;
import javax.swing.JOptionPane;


public class Exercicio1 {

    
    public static void main(String[] args) {
        
        int num=Integer.parseInt(JOptionPane.showInputDialog("Insira o número da opção do cardápio: "));
        String prato="";
        String sobremesa="";
        String bebida="";
        int calprato=0;
        int calsobrem=0;
        int calbebi=0;
        
        
        
        switch(num){
            case 1:
                prato="Vegetariano";
                sobremesa="Abacaxi";
                bebida="Chá";
                calprato=180;
                calsobrem=75;
                calbebi=20;
            break;
            
            case 2:
                prato="Peixe";
                sobremesa="Sorvete Diet";
                bebida="Suco de Laranja";
                calprato=230;
                calsobrem=110;
                calbebi=70;
            break;
            
            case 3:
                prato="Frango";
                sobremesa="Mousse Diet";
                bebida="Suco de Melão";
                calprato=250;
                calsobrem=170;
                calbebi=100;
            break;
            
            case 4:
                prato="Carne";
                sobremesa="Mousse Chocolate";
                bebida="Refrigerante Diet";
                calprato=350;
                calsobrem=200;
                calbebi=65;
            break;
            case 0:
            break;
            
            default:
                JOptionPane.showMessageDialog(null, "Opção Inválida","Opção",JOptionPane.ERROR_MESSAGE);
            break;
        }  
        
            int somacal=calprato+calsobrem+calbebi;
            JOptionPane.showMessageDialog(null, "Prato: "+prato+"  |  Sobremesa: "+sobremesa+"  |  Bebida: "+bebida+
                    "\nTotal de Calorias: "+somacal,"Opção",JOptionPane.INFORMATION_MESSAGE);
            
    }
    
}
