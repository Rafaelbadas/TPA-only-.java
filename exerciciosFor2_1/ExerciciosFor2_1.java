
package exerciciosfor2_1;

import javax.swing.JOptionPane;

public class ExerciciosFor2_1 {

   
    public static void main(String[] args) {
    int num = Integer.parseInt(JOptionPane.showInputDialog("Insira um número"));
    System.out.println("Tabuada do "+ num+
                "\n====================");
    for(int a=1;a<=10; a++){
        System.out.println(num+ " x "+a+ " = " + a*num );
    }
    }
    
}
