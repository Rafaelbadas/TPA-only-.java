
package thiago_3;
import javax.swing.JOptionPane;


public class Thiago_3 {

  
    public static void main(String[] args) {
        double compra=Double.parseDouble(JOptionPane.showInputDialog("Insira o Valor da Compra"));
       double desc=0;
        
        
        if(compra<=200.00){
             desc=0;
            
        }
        if(compra<=299.99){
            desc=compra*0.1;
            
        }
        else if(compra<=499.99){
            desc=compra*0.155;
            
        }
        else if(compra<=699.99){
            desc=compra*0.205;
            
        }
        else if(compra>700.00){
            desc=compra*0.3;            
        }
        JOptionPane.showMessageDialog(null, "Valor a pagar: "+desc +" R$");
        
       
    }
    
}
