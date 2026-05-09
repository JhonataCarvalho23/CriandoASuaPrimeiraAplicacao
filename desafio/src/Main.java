import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        String nome = "Jhonata Carvalho Silva";
        String tipoConta = "Corrente";
        double saldo = 3000.00;
        int opcao = 0;

        System.out.println("Informações do cliente");
        System.out.println("\nNome do cliente: " + nome);
        System.out.println("Tipo da conta: " + tipoConta);
        System.out.println("Saldo da conta: " + saldo);

        String menu = """
                \n** Opções **
                \n1- Consultar saldo
                2- Depositar
                3- Sacar
                4- Sair
                \nDigite a opção desejada:
                """;

        while (opcao != 4) {
            System.out.println(menu);
            opcao = leitor.nextInt();

            if (opcao == 1) {
                System.out.println("O seu saldo é " + saldo);
            } else if (opcao == 2) {
                System.out.println("Digite o valor que deseja inserir");
                double valor = leitor.nextDouble();
                saldo += valor;
                System.out.println("Novo saldo: " + saldo);
            } else if (opcao == 3) {
                System.out.println("Digite o valor que deseja sacar");
                double saque = leitor.nextDouble();

                if (saque > saldo) {
                    System.out.println("Você não tem saldo suficiente!");
                } else {
                    saldo -= saque;
                    System.out.println("Saque realizado com sucesso! Saldo atual: " + saldo);
                }
            } else if (opcao != 4) {
                System.out.println("Opçao inválida!");
            }
        }

        System.out.println("Encerrando progama...");
        System.out.println("Progama encerrado!");
    }
}