/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package exemplo.whiledo;

import javax.swing.JOptionPane;

/**
 *
 * @author aluno
 */
public class teste2 {
     
    
    public static void main(String[] args) {
        int x=0;
        String repeat="sim";
        
        while(repeat.equalsIgnoreCase("sim")){
        x=0;
        int num=Integer.parseInt(JOptionPane.showInputDialog("Insira um numero: "));
        
        while(x<=num){
            System.out.println(x);
            x++;
    
            
        }
        repeat=JOptionPane.showInputDialog("Digite sim para repetir.");
         } 
    }
    }
