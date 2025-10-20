package exercicios.atv7;

import java.util.ArrayList;
import java.util.List;

    public class Pedido {
        private List<ItemPedido> itens;

        public Pedido() {
            this.itens = new ArrayList<>();
        }

        public class ItemPedido {
            private String nome;
            private int quantidade;
            private double precoUnitario;

            public ItemPedido(String nome, int quantidade, double precoUnitario) {
                this.nome = nome;
                this.quantidade = quantidade;
                this.precoUnitario = precoUnitario;
            }

            public double calcularSubtotal() {
                return this.quantidade * this.precoUnitario;
            }
            
            public String toString() {
                return nome + " | Qtd: " + quantidade + " | Preço Un: R$" + precoUnitario + " | Subtotal: R$" + calcularSubtotal();
            }
        }

        public void adicionarItem(String nome, int quantidade, double preco) {
            ItemPedido novoItem = new ItemPedido(nome, quantidade, preco);
            this.itens.add(novoItem);
            System.out.println("Item adicionado: " + nome);
        }

        public double valorTotal() {
            double total = 0.0;
            for (ItemPedido item : this.itens) {
                total += item.calcularSubtotal();
            }
            return total;
        }
        
        public void mostrarItens() {
            System.out.println("\n--- Detalhes do Pedido ---");
            if (this.itens.isEmpty()) {
                System.out.println("O pedido não contém itens.");
                return;
            }
            for (ItemPedido item : this.itens) {
                System.out.println("  - " + item);
            }
            System.out.println("--------------------------");
        }
    }
