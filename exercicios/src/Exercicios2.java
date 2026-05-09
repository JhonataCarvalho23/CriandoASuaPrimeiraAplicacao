import java.util.Scanner;

public class Exercicios2 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        // Par ou ímpar
        System.out.println("--- Par ou ímpar ---");

        System.out.println("Digite um número");
        int numero = leitor.nextInt();

        int resultado = numero % 2;

        if (resultado == 0) {
            System.out.println("Número par!");
        } else {
            System.out.println("Número ímpar!");
        }

        // Positivo ou Negativo
        System.out.println("--- Positivo ou negativo ---");

        System.out.println("Digite um número");
        int num = leitor.nextInt();

        if (num > 0) {
            System.out.println("Número positivo!");
        } else {
            System.out.println("Número negativo!");
        }


        // Comparação entre dois números
        System.out.println("--- Comparação entre dois números ---");

        System.out.println("Digite o primeiro número");
        int num1 = leitor.nextInt();
        System.out.println("Digite o segundo número");
        int num2 = leitor.nextInt();

        String igual = String.format("O número %s é igual ao número %s", num1, num2);
        String maior = String.format("O número %s é diferente do número %s! O número %s é maior que o %s!", num1, num2, num1, num2);
        String menor = String.format("O número %s é diferente do número %s! O número %s é menor que o %s!", num1, num2, num1, num2);

        if (num1 == num2) {
            System.out.println(igual);
        } else if (num1 > num2) {
            System.out.println(maior);
        } else {
            System.out.println(menor);
        }

        // Menu de opções
        System.out.println("--- Menu de opções ---");

        int escolha = 0;

        while (escolha != 3) {

            System.out.println("1. Calcular àrea do quadrado");
            System.out.println("2. Calcular àrea do circulo");
            System.out.println("3. Sair");
            System.out.println("Escolha uma opção");
            escolha = leitor.nextInt();

            if (escolha == 1) {
                System.out.println("Digite o lado do quadrado");
                double lado = leitor.nextDouble();
                double areaQuadrado = lado * lado;
                System.out.println("A àrea do quadrado é: " + areaQuadrado);
            } else if (escolha == 2){
                System.out.println("Digite o raio do circulo");
                double raio = leitor.nextDouble();
                double areaCirculo = 3.14 * raio * raio;
                System.out.println("A àrea do circulo é: " + areaCirculo);
            } else if (escolha == 3) {
                System.out.println("Progama encerrado.");
            } else {
                System.out.println("Opção inválida! Tente novamente.");
            }
        }

        // Tabuada
        System.out.println("--- Tabuada ---");

        System.out.println("Digite um número");
        int numTabuada = leitor.nextInt();

        System.out.println("Tabuada do número " + numTabuada);
        for (int i = 1; i < 10; i++) {
            System.out.println(numTabuada + " x " + i + " = " + (numero * i));
        }

        // Fatorial
        System.out.println("--- Fatorial ---");

        System.out.println("Digite um número");
        int numParaFatorar = leitor.nextInt();
        int fatorial = 1;

        for (int i = 0; i <= numero; i++) {
            fatorial *= i;
        }

        System.out.printf("O fatorial de " + numParaFatorar + " é: " + fatorial);
    }
}