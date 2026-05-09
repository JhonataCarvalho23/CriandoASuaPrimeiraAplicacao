import java.util.Scanner;

public class LoopFor {
    public static void main(String[] args) {

        Scanner leitura = new Scanner(System.in);

        double media = 0;
        double nota = 0;

        // "i = 0" onde o laço de repetição começa. "i < 5" até onde o laço vai se repetir (começa em 0). "i++" quantidade que vai ser incrementada a cada repetição.
        for (int i = 0; i < 5; i++) {
            System.out.println("Digite sua nota para o filme: ");
            nota = leitura.nextDouble();
            media += nota;
        }

        double avaliacao = (media / 5) / 2;
        System.out.println("Avaliação: " + avaliacao);
    }
}