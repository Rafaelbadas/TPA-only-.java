
package exercício28.agosto1;
import javax.swing.JOptionPane;

public class Exercício28Agosto1 {

    
    public static void main(String[] args) {
      
        
      int a=Integer.parseInt(JOptionPane.showInputDialog("Insira um Número: "));
      int op1, b, c;
     
      
      
      do{
          op1 = Integer.parseInt(JOptionPane.showInputDialog(
                  "Menu"+
                  "\n====================="+
                  "\n1 - Exibir a Tabuada"+
                  "\n----------------------"+
                  "\n2 - Verificar se é Par ou Ímpar"+
                  "\n----------------------"+
                  "\n3 - Calcular a Raiz Quadrada"+
                  "\n----------------------"+
                  "\n4 - Calcular a Potência"+
                  "\n----------------------"+
                  "\n5 - Exibir seus divisores"+
                  "\n----------------------"+
                  "\n6 - Exibir as tabuadas de 1 a 10"+
                  "\n----------------------"+
                  "\n0 - Encerrar"));
                 
          switch(op1){
              case 1:
                int tab=(int) a*2;
                JOptionPane.showMessageDialog(null, "Tabuada: "+a+" x 2 = " + tab);
              break;
              
              
              case 2:
                  int imp=(int) (a%2);
                  if(imp<=0){
                      JOptionPane.showMessageDialog(null, "Par");
                      
                  }else{
                      JOptionPane.showMessageDialog(null, "Ímpar");
                  }
              break;
              
              
              case 3:
                  double raiz=Math.sqrt(a);
                  JOptionPane.showMessageDialog(null, "Raiz Quadrada: "+raiz);
              break;
              
              
              case 4:
                  int pot= (int) (a*a);
                  JOptionPane.showMessageDialog(null, "Potência: "+pot);
              break;
              
              
              case 5:
                   
                    for ( b = 1; b <= a; b++)
                    {
                       c = (int) (a % b);
                       if ( c == 0)
                       {
                          JOptionPane.showMessageDialog(null, b);
                       }
                    }
                 
                 
                     
                  
              break;
              
              
              case 6:
              for(int e=1;e<=10; e++){
                JOptionPane.showMessageDialog(null,a+ " x "+e+ " = " + e*a );
                }
              break;    
              
              case 0:
                System.exit(0);
          }
          
      }while (a!=0);
    }
    
}
