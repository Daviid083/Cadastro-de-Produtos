public class Utilitario {

    public static boolean validarPreco(double preco) {
        return preco > 0;
    }

    public static boolean validarQuantidade(int quantidade) {
        return quantidade >= 0;
    }

    public static double aplicarDesconto(double preco, double percentual) {
        return preco - (preco * percentual / 100);
    }

    public static void exibirCabecalho() {
        System.out.println(" ---- SISTEMA DE PRODUTOS -----");
    }

    // Método criado por mim
    public static void linha() {
        System.out.println("---------------------------");
    }

    // Método criado por mim
    public static void menu() {
        System.out.println("\n1 - Aumentar estoque");
        System.out.println("2 - Diminuir estoque");
        System.out.println("3 - Aplicar desconto");
        System.out.println("4 - Valor do estoque");
        System.out.println("5 - Mostrar produto");
        System.out.println("0 - Sair");
    }
}