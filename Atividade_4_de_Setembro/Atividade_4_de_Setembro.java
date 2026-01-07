
package atividade_4_de_setembro;

import javax.swing.JOptionPane;


public class Atividade_4_de_Setembro {

    
    public static void main(String[] args) {
     String escolha;
     int resposta;
        do{
        int num=(int)(Math.random()*101);
        int lista = 0;
        int lista2 = 7;
        int ponto = 0;
        System.out.print(num+"|");
           
        do{

            resposta=Integer.parseInt(JOptionPane.showInputDialog(
                    "\nAdivinhe um numero de 1 a 100!"+
                    "\nVocê tem "+lista2+" Tentativas!"));
            lista++;
            lista2--;
            
            
            
            
            
                if(resposta>100 || resposta>=0)
                {
                     JOptionPane.showMessageDialog(null, "Errou, númeoro inválido ");
                     lista2++;
            
            
                
                }
                
                else if(resposta>num)
                {
                     JOptionPane.showMessageDialog(null, "Errou, o número é menor ");
                }
                
                
                else if(resposta<num){
                
                     JOptionPane.showMessageDialog(null, "Errou, o número é maior ");
                }
                 
                 
                else if(resposta==num)
                {
                     JOptionPane.showMessageDialog(null, "Acertou com: "+lista+" tentativas"+
                             "\n o número era: "+num);
                }
                 
                 switch(lista){
                    case 1: 
                        ponto+=100;
                    break;
                    
                    case 2: 
                        ponto+=80;
                    break;
                    
                    case 3: 
                        ponto+=60;
                    break;
                    
                    case 4: 
                        ponto+=50;
                    break;
                    
                    case 5: 
                        ponto+=40;
                    break;
                    
                    case 6: 
                        ponto+=20;
                    break;
                    
                    case 7: 
                        ponto+=10;
                    break;
                    
                    case 0:
                        ponto+=0;
                    break;
                }
             
                
        }while(resposta!=num && lista <7);
        
        
        
        JOptionPane.showMessageDialog(null, "Sua Pontuação: "+ponto );
        escolha=JOptionPane.showInputDialog("Deseja tentar de novo?");
        
        }while(escolha.equalsIgnoreCase("sim"));
        
        
        
}}
