package entitie;

import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private int numeroPedido;
    private List<Produto> produtos = new ArrayList<>();

    public void adicionarProduto(Produto produto) {
        produtos.add(produto);
    }

    public double calcularTotal() {
        double valorTotal = 0;
        for (Produto p : produtos) valorTotal += p.getPreco();
        if (valorTotal < 50) valorTotal += 8;
        return valorTotal;
    }

    public void gerarNumeroPedido(int numero) {
        this.numeroPedido = numero;
    }
}