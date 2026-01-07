
package exerciciodia8;

import javax.swing.JOptionPane;


public class Exerciciodia8 {

    
    public static void main(String[] args) {
        int num= 0; 
        do{
         num = Integer.parseInt(JOptionPane.showInputDialog(
            "      ==========================\n" +
            "      1 - Painel de Controle\n" +
            "      2 - Dispositivos e Impressoras\n" +
            "      3 - Programas Padrão\n" +
            "      4 - Ajuda e Suporte\n" +
            "      0 - Encerrar\n" +
            "      =========================="));
        
        }while(num!=0);
        
        switch(num){
            case 1:
               
                    
                
                int numero = Integer.parseInt(JOptionPane.showInputDialog("==============================\n"+
                                                                            "PAINEL DE CONTROLE\n" +
                                                                            "1 - Opções de Pasta\n" +
                                                                            "2 - Gerenciador de Dispositivos\n" +
                                                                            "3 – Vídeo\n" +
                                                                            "4 - Sistema\n" +
                                                                            "0 - Voltar\n" +
                                                                            "=============================="));
                
                
      
                    switch(numero){
                        case 1:
                        JOptionPane.showMessageDialog(null,"============================== \n" +
                                            "Personalizar Pastas \n" +
                                            "============================= ");
                        break;
                        case 2:
                        JOptionPane.showMessageDialog(null,"============================== \n" +
                                                "Drivers dos Dispositivos \n" +
                                                "============================== ");
                        break;
                        case 3:
                        JOptionPane.showMessageDialog(null,"============================== \n" +
                                                "Resolução de Vídeo \n" +
                                                "============================= ");
                        break;
                        case 4:
                        JOptionPane.showMessageDialog(null,"============================== \n" +
                                            "Recuperação do Sistema \n" +
                                            "============================= ");
                        break;
                        case 0:
                        JOptionPane.showMessageDialog(null,"============================== \n" +
                                            "Retornar ao menu anterior \n" +
                                            "============================= ");
                    }
        
                
                
            break;
            case 2:
                JOptionPane.showMessageDialog(null,"============================== \n" +
                                        "Adicionar / remover hardware \n" +
                                        "============================= ");
            break;
            case 3:
                JOptionPane.showMessageDialog(null,"============================== \n" +
                                        "Definir programa como padrão \n" +
                                        "============================= ");
            break;
            case 4:
                JOptionPane.showMessageDialog(null," \n" +
                                        "============================== \n" +
                                        "Consultar ajuda online  \n" + "==============================");
            break;
            case 0:
            break;
            default:
                JOptionPane.showMessageDialog(null,"error");
            break;
        }while(num!=0);
        
        
    }
    
}
