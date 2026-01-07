
package exerciciosfor2_2;

import javax.swing.JOptionPane;


public class ExerciciosFor2_2 {

    
    public static void main(String[] args) {
        
        int num = Integer.parseInt(JOptionPane.showInputDialog("Insira um número"));
    System.out.println("Tabuada do "+ num+ "  (invertida)  "+
                "\n====================");
    for(int a=10;a>=1; a--){
        System.out.println(num+ " x "+a+ " = " + a*num );
    }
    }
    
}
