package exercicios.atv5;

import javax.swing.JOptionPane;

public class Calculadora {
    public static void main(String[] args) {
        String numero1 = JOptionPane.showInputDialog("Primeiro valor: ");
        String numero2 = JOptionPane.showInputDialog("Segundo valor: ");
        
        String opr = JOptionPane.showInputDialog("Escolha a operação: "
            + "\n+  Soma"
            + "\n-  Subtração" 
            + "\n*  Multiplicação"
            + "\n/  Divisão");
        
        double resultado = 0;
        boolean operacaoValida = true;
        
            double n1 = Double.parseDouble(numero1);
            double n2 = Double.parseDouble(numero2);
            
           if (opr.equals("+")) {
                resultado = n1 + n2;
            } else if (opr.equals("-")) {
                resultado = n1 - n2;
            } else if (opr.equals("*")) {
                resultado = n1 * n2;
            } else if (opr.equals("/")) {
                if (n2 != 0) {
                    resultado = n1 / n2;
                } else {
                    JOptionPane.showMessageDialog(null, "Erro: Divisão por zero!");
                    operacaoValida = false;
                }
            } else {
                JOptionPane.showMessageDialog(null, "Operação inválida!");
                operacaoValida = false;
            }
            
            if (operacaoValida) {
                JOptionPane.showMessageDialog(null, "Resultado: " + resultado);
            }
    }
}
