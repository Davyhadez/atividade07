package exercicios.atv7;

public class Main {
    public static void main(String[] args) {
        
        Pedido meuPedido = new Pedido();

        meuPedido.adicionarItem("chopp de vinho", 2, 15.00);

        meuPedido.adicionarItem("pringles", 1, 12.90);
        
        meuPedido.adicionarItem("x-tudo", 1, 35.00);

        meuPedido.mostrarItens();

        double total = meuPedido.valorTotal();
        
        System.out.printf("\nO valor total do pedido é: R$ %.2f\n", total);
    }
}

