import applications.FormaPagamento;

public class Cliente {
    private String nome;
    private String email;
    private String senha;

    public Cliente(String nome, String email, String senha) {
        this.nome = nome;
        this.email = email;
        this.senha = senha;
    }

    public boolean autenticar(String email, String senha) {
        return this.email.equals(email) && this.senha.equals(senha);
    }

    public static class Pagamento {
        private FormaPagamento formaPagamento;

        public Pagamento(FormaPagamento formaPagamento) {
            this.formaPagamento = formaPagamento;
        }

        public boolean validarPagamento() {
            return true;
        }
    }
}