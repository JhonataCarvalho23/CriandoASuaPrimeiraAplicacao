import java.util.Scanner;
public class Clientes {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        Conta cliente1 = new Conta();

        int opcao = 0;

        cliente1.setNome("Jhonata Carvalho Silva");
        cliente1.setTipoDaConta("Corrente");
        cliente1.setSaldo(3200);

        cliente1.exibaInformacoes();

        while (opcao != 4){
            cliente1.exibaMenu();
            opcao = leitor.nextInt();

            if (opcao == 1){
                cliente1.verSaldo();
            } else if (opcao == 2){
                System.out.println("\nDigite o valor que deseja inserir");
                int valorDoDeposito = leitor.nextInt();
                cliente1.deposita(valorDoDeposito);
            } else if (opcao == 3){
                System.out.println("\nDigite o valor que deseja sacar");
                int valorDoSaque = leitor.nextInt();
                cliente1.sacar(valorDoSaque);
            } else if (opcao != 4){
                System.out.println("Opção inválida!");
            }
        }

        System.out.println("Progama encerrado!");
    }
}