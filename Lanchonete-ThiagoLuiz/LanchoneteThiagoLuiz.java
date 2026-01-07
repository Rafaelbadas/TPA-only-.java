
package lanchonete.thiagoluiz;

import javax.swing.JOptionPane;


public class LanchoneteThiagoLuiz {

    
    public static void main(String[] args) {
        double valor = 0;
        double pgmnt = 0;
        double troco = 0;
        double quantidade = 0;
        String comanda = "";
        
        
   
       
        int pedido;
        int pedido2;
        int mesa=Integer.parseInt(JOptionPane.showInputDialog("Lanchonete Coma Bem!" +
                "\nDigite o número da mesa do consumidor: "));
        
        do{
            pedido=Integer.parseInt(JOptionPane.showInputDialog("Escolha sua opção de lanche e digite o código correspondente:              "
                    + "\n"
                    + "\nMenu "
                    + "\n1 – Bauru............................ R$ 4,50 "
                    + "\n2 – X Salada ........................ R$ 6,00 "
                    + "\n3 – X Frango ........................ R$ 7,00 "
                    + "\n4 – X Bacon ......................... R$ 8,00 "
                    + "\n5 – X Tudo .......................... R$ 10,00 "
                    + "\n6 – Hot Dog.......................... R$ 4,00 "
                    + "\n7 – Nenhum lanche \n"));

                    
            switch(pedido){
                case 1: 
                    quantidade=Integer.parseInt(JOptionPane.showInputDialog("Quantos Lanches?"));
                valor=valor+4.50*quantidade;
                comanda+= quantidade + "    Baurus\n";
                    
                break;
                
                case 2: 
                    quantidade=Integer.parseInt(JOptionPane.showInputDialog("Quantos Lanches?"));
                valor=valor+6.00*quantidade;
                    comanda+= quantidade + "    X-Saladas\n";
                break;
                
                case 3: 
                    quantidade=Integer.parseInt(JOptionPane.showInputDialog("Quantos Lanches?"));
                valor=valor+7.00*quantidade;
                    comanda+= quantidade + "    X-Frangos\n";
                break;
                
                case 4: 
                    quantidade=Integer.parseInt(JOptionPane.showInputDialog("Quantos Lanches?"));
                valor=valor+8.00*quantidade;
                    comanda+= quantidade + "    X-Bacons\n";
                   
                break;
                
                case 5: 
                    quantidade=Integer.parseInt(JOptionPane.showInputDialog("Quantos Lanches?"));
                valor=valor+10.00*quantidade;
                   comanda+= quantidade + "     X-Tudos\n";
                break;
                
                case 6: 
                    quantidade=Integer.parseInt(JOptionPane.showInputDialog("Quantos Lanches?"));
                valor=valor+4.00*quantidade;
                    comanda+= quantidade + "    Hot Dogs\n";
                    
                break;
                
                case 7:
                break;
                
                default:
                    JOptionPane.showMessageDialog(null,"Número Inválido","ERRO",JOptionPane.ERROR_MESSAGE);
                break;
            }
            
        }while(pedido!=7);
        
        do{
            pedido2=Integer.parseInt(JOptionPane.showInputDialog("Escolha sua opção de bebida e digite o código correspondente:             "
                    +"\n"
                    + "\n1 – Refrigerante lata ................ R$ 4,00 "
                    + "\n2 – Refrigerante 600 ml .............. R$ 5,00 "
                    + "\n3 – Suco natural...................... R$ 5,50 "
                    + "\n4 – Suco.............................. R$ 4,00 "
                    + "\n5 – Água com gás...................... R$ 4,50 "
                    + "\n6 – Água sem gás...................... R$ 3,00 "
                    + "\n7 – Nenhuma bebida   "));
            
            switch(pedido2){
                case 1:
                    quantidade=Integer.parseInt(JOptionPane.showInputDialog("Quantas Bebidas?"));
                    valor=valor+4.00*quantidade;
                    comanda+= quantidade + "    Refri Lata\n";
                break;
                
                case 2:
                    quantidade=Integer.parseInt(JOptionPane.showInputDialog("Quantas Bebidas?"));
                    valor=valor+5.00*quantidade;
                    comanda+= quantidade + "    Refri 600ml\n";
                break;
                
                case 3:
                    quantidade=Integer.parseInt(JOptionPane.showInputDialog("Quantas Bebidas?"));
                    valor=valor+5.50*quantidade;
                    comanda+= quantidade + "    Sucos Naturais\n";
                break;
                    
                case 4:
                    quantidade=Integer.parseInt(JOptionPane.showInputDialog("Quantas Bebidas?"));
                    valor=valor+4.00*quantidade;
                    comanda+= quantidade + "    Sucos\n";
                break;
                
                case 5:
                    quantidade=Integer.parseInt(JOptionPane.showInputDialog("Quantas Bebidas?"));
                    valor=valor+4.50*quantidade;
                    comanda+= quantidade + "    Águas Com Gás\n";
                break;
                
                case 6:
                    quantidade=Integer.parseInt(JOptionPane.showInputDialog("Quantas Bebidas?"));
                    valor=valor+3.00*quantidade;
                    comanda+= quantidade + "    Águas\n";
                break;
                
                case 7:
                break;
                
                default:
                    JOptionPane.showMessageDialog(null,"Número Inválido","ERRO",JOptionPane.ERROR_MESSAGE);
                break;
            }
            
        }while(pedido2!=7);
        
        
        pgmnt=Double.parseDouble(JOptionPane.showInputDialog("Mesa: "+mesa
                +"\nPedidos:   "
                +"\n"+
                comanda+
                "\nValor Total:   R$"+valor
                +"\n"
                +"Insira o pagamento: "
                ));
        
        if(pgmnt>valor){
           troco=pgmnt-valor;
           JOptionPane.showMessageDialog(null, "Troco: R$"+troco);
        }
        else if(pgmnt<valor)
        {
            troco=valor-pgmnt;
            JOptionPane.showMessageDialog(null, "Valor Insuficiente, faltam: R$"+troco);
        
        }
        
    }
    
    
    
}
