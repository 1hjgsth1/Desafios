import java.util.ArrayList;
import java.util.Scanner;

public class D_3 {

    static double saldo = 100.0;

    static ArrayList<String> nomes = new ArrayList<>();
    static ArrayList<Double> precos = new ArrayList<>();
    static ArrayList<Integer> quantidades = new ArrayList<>();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int opcao;

        do {

            System.out.println("\n====== MENU ======");
            System.out.println("[1] - Compra");
            System.out.println("[2] - Venda");
            System.out.println("[3] - Estoque");
            System.out.println("[4] - Financeiro");
            System.out.println("[5] - Encerrar");

            opcao = sc.nextInt();

            switch (opcao) {

                // COMPRA
                case 1:
                    System.out.println("Nome do produto:");
                    String nome = sc.next();

                    System.out.println("Preço do produto:");
                    double preco = sc.nextDouble();

                    System.out.println("Quantidade:");
                    int qtd = sc.nextInt();

                    nomes.add(nome);
                    precos.add(preco);
                    quantidades.add(qtd);

                    saldo -= preco * qtd;

                    System.out.println("Compra realizada!");
                    break;

                // VENDA
                case 2:
                    System.out.println("Nome do produto para vender:");
                    String nomeVenda = sc.next();

                    if (nomes.contains(nomeVenda)) {

                        int index = nomes.indexOf(nomeVenda);

                        System.out.println("Quantidade para vender:");
                        int qtdVenda = sc.nextInt();

                        if (quantidades.get(index) >= qtdVenda) {

                            double precoVenda = precos.get(index) * 1.05;

                            saldo += precoVenda * qtdVenda;

                            quantidades.set(index,
                                    quantidades.get(index) - qtdVenda);

                            System.out.println("Venda realizada!");
                        } else {
                            System.out.println("Estoque insuficiente.");
                        }

                    } else {
                        System.out.println("Produto não encontrado.");
                    }
                    break;

                // ESTOQUE
                case 3:
                    System.out.println("\n=== ESTOQUE ===");

                    for (int i = 0; i < nomes.size(); i++) {
                        System.out.println(
                                nomes.get(i) +
                                        " | Preço: R$" + precos.get(i) +
                                        " | Quantidade: " + quantidades.get(i)
                        );
                    }
                    break;

                // FINANCEIRO
                case 4:
                    System.out.println("Saldo atual: R$" + saldo);
                    break;

                case 5:
                    System.out.println("Encerrando...");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }

        } while (opcao != 5);

        sc.close();
    }
}