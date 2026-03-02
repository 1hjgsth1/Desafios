import java.util.Scanner;

public class D_2 {
    public static void main(String[] args) {

        System.out.println("Digite o primeiro numero: ");
        Scanner sc = new Scanner(System.in);
        double numero1 = sc.nextInt();
        System.out.println("Digite o segundo numero: ");
        double numero2 = sc.nextInt();

        System.out.println("Escolha uma operacão: ");

        String opcao = sc.next();

        if (opcao.equals("+")) {
            System.out.println("O resultado é: " + numero1 + numero2);
        }

        if (opcao.equals("-")) {

            System.out.println("O resultado é: " + (numero1 - numero2));

        }

        if (opcao.equals("*")) {

            System.out.println("O resultado é: " + (numero1 * numero2));

        }

        if (opcao.equals("/")) {

            System.out.println("O resultado é: " + (numero1 / numero2));

        }

    }

}