package applications;

import entitie.Pedido;
import entitie.Produto;

public class SistemaDelivery {
    public static void main(String[] args) {
        Cliente cliente = new Cliente("João", "joao@email.com", "123");

        if (!cliente.autenticar("joao@email.com", "123")) {
            System.out.println("Usuário ou senha inválidos.");
            return;
        }

        Pedido pedido = new Pedido();
        pedido.adicionarProduto(new Produto("Pizza", 35));
        pedido.adicionarProduto(new Produto("Refrigerante", 10));

        System.out.println("Total: R$ " + pedido.calcularTotal());

        Cliente.Pagamento pagamento = new Cliente.Pagamento(FormaPagamento.PIX);

        if (!pagamento.validarPagamento()) {
            System.out.println("Cliente.entitie.Pagamento não autorizado.");
        } else {
            pedido.gerarNumeroPedido(1001);
            System.out.println("entitie.Pedido realizado com sucesso.");
        }
    }
}