
package atividade.pkg21agosto;
import javax.swing.JOptionPane;

public class Atividade21Agosto {

    
    @SuppressWarnings("empty-statement")
    public static void main(String[] args) {
        int op4=0;
        int op3=0;
        int op2=0;
        int op1=0; 
        do{
                op1=Integer.parseInt( JOptionPane.showInputDialog("Menu Principal"+
                "\n-------------------------"+
                "\n1- Início"+
                "\n2- Inserir"+
                "\n3- Layout"+
                "\n0- Encerrar"+
                "\n-------------------------"));
        
        switch(op1){
            case 1:
                op2=Integer.parseInt( JOptionPane.showInputDialog("Início"+
                "\n-------------------------"+
                "\n1- Recortar"+
                "\n2- Copiar"+
                "\n3- Colar"+
                "\n4- Formatar"+
                "\n0- Voltar"+
                "\n-------------------------"));
               
              
            
                case 2:
                
                op3=Integer.parseInt( JOptionPane.showInputDialog("Inserir"+
                "\n-------------------------"+
                "\n1- Tabela"+
                "\n2- Imagem"+
                "\n3- Clip"+
                "\n0- Voltar"+
                "\n-------------------------"));
                    
                    switch(op3){
                       
                    
                    case 2: op4=Integer.parseInt( JOptionPane.showInputDialog("Imagem"+
                    "\n-------------------------"+
                    "\n1- Desktop"+
                    "\n2- Meus Documentos"+
                    "\n3- Meu Computador"+
                    "\n4- Meus Locais de Rede"+
                    "\n0- Voltar"+
                    "\n-------------------------")); 
                    
                     
                    break;
                    
                    
                    case 0:
                    break;
                     default:
                JOptionPane.showMessageDialog(null,"Opção Inválida","Erro",JOptionPane.ERROR_MESSAGE);
                   
                  }  
            break;
            
            
            case 3:
                op4=Integer.parseInt( JOptionPane.showInputDialog("Layout"+
                "\n-------------------------"+
                "\n1- Margem"+
                "\n2- Colunas"+
                "\n3- Quebras "+
                "\n4- Hifenização"+
                "\n0- Voltar"+
                "\n-------------------------"));
                switch(op4){
                    case 0:
                      break;
                      default:
                          JOptionPane.showMessageDialog(null, "ERROR");
                        }
            break;
            
            case 0:
            break;
            
            
                
        }}while(op1!=0);
       
    
    
}}
