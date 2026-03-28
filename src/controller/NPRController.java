
package controller;
import br.pilhaint.util.PilhaInt;
import javax.swing.JOptionPane;

public class NPRController {
    public NPRController(){
        super();
    }

    
    public void InseriValor(PilhaInt p, int valor){
        p.push(valor);
    }
    
    public int npr(PilhaInt p, String op) throws Exception{
        while(!op.contains("/") && !op.contains("+") && !op.contains("-") && !op.contains("*")){ 
          op = JOptionPane.showInputDialog("Operação inválida, tente novamente: ");          
        }
        
        if(p.pilhavazia()){
            throw new Exception("Pilha vazia");
        }
        
        int num1 = p.pop();         
        
        if(p.pilhavazia()){
            throw new Exception("Valores insuficientes");
        }        
        
        int num2 = p.pop();        
        
        int resultado = 0;
        
       switch(op){
            case "+":
                resultado = num1 + num2;
                p.push(resultado);
                break;

            case "-":
                resultado = num2 - num1;
                p.push(resultado);                
                break;

            case "*":
                resultado = num1 * num2;
                p.push(resultado);                
                break;

            case "/":
                if(num1 == 0){
                    throw new Exception("Divisão por zero!");
                }
                resultado = num2 / num1;
                p.push(resultado);                
                break;
        }
      
      return resultado;
    }
    
}
