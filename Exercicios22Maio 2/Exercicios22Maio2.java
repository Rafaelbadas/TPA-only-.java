
package exercicios22maio.pkg2;

import javax.swing.JOptionPane;


public class Exercicios22Maio2 {


    public static void main(String[] args) {
       int salario=0;
       int media;   
       int total=0;    
       int maior=0;
       int menor=1000;
        for(int i = 1;i<=30;i++){
        
          salario = (int)(Math.random()*1000);
          maior=Math.max(salario, maior);
          menor=Math.min(salario, menor);
          total += salario;
          
        
        }
       media= total/salario;
       JOptionPane.showMessageDialog(null, "Media de Salários: "+media+
               "\nSalário Maior: "+maior+
               "\nSalário Menor: "+menor);
        
    }
    
}
