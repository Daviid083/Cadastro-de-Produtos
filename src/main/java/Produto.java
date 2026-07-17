public class Produto {

    private String nome;
    private int codigo;
    private double preco;
    private int estoque;

    public Produto(String nome, int codigo, double preco, int estoque) {
        this.nome = nome;
        this.codigo = codigo;
        this.preco = preco;
        this.estoque = estoque;
    }

    public void aumentarEstoque(int quantidade) {
        estoque += quantidade;
    }

    public void diminuirEstoque(int quantidade) {
        if (quantidade <= estoque) {
            estoque -= quantidade;
        } else {
            System.out.println("Estoque insuficiente.");
        }
    }

    public double calcularValorEstoque() {
        return preco * estoque;
    }

    public void exibirInformacoes() {
        System.out.println("\nNome: " + nome);
        System.out.println("Código: " + codigo);
        System.out.println("Preço: R$ " + preco);
        System.out.println("Estoque: " + estoque);
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }
}