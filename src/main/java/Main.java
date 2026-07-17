import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Utilitario.exibirCabecalho();

        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("Código: ");
        int codigo = sc.nextInt();

        double preco;

        do {
            System.out.print("Preço: ");
            preco = sc.nextDouble();
        } while (!Utilitario.validarPreco(preco));

        int estoque;

        do {
            System.out.print("Estoque: ");
            estoque = sc.nextInt();
        } while (!Utilitario.validarQuantidade(estoque));

        Produto produto = new Produto(nome, codigo, preco, estoque);

        int opcao;

        do {

            Utilitario.menu();

            System.out.print("Opção: ");
            opcao = sc.nextInt();

            switch (opcao) {

                case 1:
                    System.out.print("Quantidade: ");
                    produto.aumentarEstoque(sc.nextInt());
                    break;

                case 2:
                    System.out.print("Quantidade: ");
                    produto.diminuirEstoque(sc.nextInt());
                    break;

                case 3:
                    System.out.print("Desconto (%): ");
                    double desconto = sc.nextDouble();
                    produto.setPreco(Utilitario.aplicarDesconto(produto.getPreco(), desconto));
                    break;

                case 4:
                    System.out.println("Valor do estoque: R$ " + produto.calcularValorEstoque());
                    break;

                case 5:
                    produto.exibirInformacoes();
                    break;

                case 0:
                    System.out.println("Fim do programa.");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }

        } while (opcao != 0);

        sc.close();
    }
}