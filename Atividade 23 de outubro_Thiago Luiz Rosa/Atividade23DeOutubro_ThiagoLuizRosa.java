package atividade.pkg23.de.outubro_thiago.luiz.rosa;
import java.util.Random;
import javax.swing.JOptionPane;


public class Atividade23DeOutubro_ThiagoLuizRosa {

    
    public static void main(String[] args) {
        
    
        String op = null;
        int resposta;
        int erros=0;
        int acertos = 0;
        int opErro = 0;
        String result = "";
        int tab = 0;
        int total=0;
        double porcent1=0;
        double porcent2=0;
        int optab;
        
        do{
            int a= new Random().nextInt(10) + 1;
            int b= new Random().nextInt(10) + 1;
            int resultado= a*b;
            
            
            resposta=Integer.parseInt(JOptionPane.showInputDialog(a+" x "+b+" = ?"));
            if(resposta==resultado)
            {
                acertos++;
                op=JOptionPane.showInputDialog("Acertou! "+"\nTentar novamente? (s/n)");
                
                        
                
            }else
            {
                erros++;
                
               
                    optab=Integer.parseInt(JOptionPane.showInputDialog("Deseja ver a tabuada? "
                            + "\nDigite o número que deseja ver: " +a+ ", " +b+ " ou 0 para sair"));
                     
                    
                    for(int g=1;g<=10; g++){
                    tab=optab*g;
                    result += optab + " x " + g + " = " + tab + "\n"; 
                    
                    
                      }
                        JOptionPane.showMessageDialog(null, result);
                    
                    
                    
                    
                
                op=JOptionPane.showInputDialog("Tentar novamente? (s/n)");
                
            }
            
            
            
        }while(!"n".equalsIgnoreCase(op));
        
        total=erros+acertos;
        
        
        porcent1=(acertos*100)/total;
        porcent2=(erros*100)/total;
        
        
        JOptionPane.showMessageDialog(null,"Total: "+total+
                "\n Acertos: "+acertos+" - "+ porcent1+ "%"+
                "\n Erros: "+erros+" - "+porcent2+ "%");
        
        
        
        
    }
    
}
