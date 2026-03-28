package view;
import controller.NPRController;
import javax.swing.JOptionPane;
import br.pilhaint.util.PilhaInt;

public class Principal {
    public static void main(String[] args) throws Exception{
        NPRController npr = new NPRController();
        int decisao = 0;
        PilhaInt p = new PilhaInt();
        while(decisao != 9){
            decisao = Integer.parseInt(JOptionPane.showInputDialog(
                "1- digitar número \n" +
                "2- adicionar operação e finalizar \n" +
                "9- sair "
            ));
            int cont = 0;
            switch(decisao){
                case 1:
                    int num = Integer.parseInt(JOptionPane.showInputDialog("digite um número: "));
                    npr.InseriValor(p, num);
                    cont = cont + 1;
                    break;

                case 2:
                    String op = JOptionPane.showInputDialog("digite uma operação: ");
                    
                    System.out.println(npr.npr(p, op));
                    break;
                    
                case 9:
                    System.exit(0);
            }
        }
    }
}
