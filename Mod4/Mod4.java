
package mod4;

import javax.swing.JOptionPane;


public class Mod4 {

   
    public static void main(String[] args) {
        
        int min=Integer.parseInt(JOptionPane.showInputDialog("Insira um tempo em minutos: "));
        //horas
        int horas=(int)(min/60);
            min= min%60;
           
        //Dias
        int dias=(int)(horas/24);
            horas=horas%24;
        
        //Meses
        int meses=(int)(dias/30);
            dias=dias%30;
        
        //Anos
        int horas=(int)(min/60);
            min= min%60;
       
        
        
        
        
        
        
        
        
        
        
        
        
    }
    
}
