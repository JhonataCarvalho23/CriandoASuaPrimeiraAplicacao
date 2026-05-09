import java.util.Random;
import java.util.Scanner;

public class MetodosDoJogo {
    Scanner leitor = new Scanner(System.in);

    public void desejaJogar(){
        int opcaoJogo;
        System.out.println("--- MetodosDoJogo de Adivinhação ---");
        System.out.println("\nVocê quer jogar? ([1] Sim, [2] Não)");
        opcaoJogo = leitor.nextInt();

        if (opcaoJogo == 1){
            jogar();
        } else {
            System.out.println("Encerrando programa...");
            System.out.println("Progama encerrado!");
        }
    }
    public void jogar(){
        int numeroGerado = new Random().nextInt(30);
        int tentativa = 0;
        int numeroDigitado = 0;

        while (tentativa < 5) {
            System.out.println("Digite um número para tentar adivinhar o número secreto: ");
            numeroDigitado = leitor.nextInt();
            tentativa++;

            if (numeroDigitado == numeroGerado) {
                System.out.println("Parabéns, você acertou o número secreto em " + tentativa + " tentativas!");
                break;
            } else if (numeroDigitado > numeroGerado) {
                System.out.println("Tentativa: " + tentativa + "! Tente um número menor: ");
            } else {
                System.out.println("Tentativa: " + tentativa + "! Tente um número maior: ");
            }
        }

        if (tentativa == 5 && numeroDigitado != numeroGerado) {
            System.out.println("Você atingiu o limite de tentativas e não conseguiu acertar o número secreto! O número secreto era: " + numeroGerado);
        }
    }
}

