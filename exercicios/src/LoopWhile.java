import java.util.Scanner;

public class LoopWhile {
    public static void main(String[] args) {

        Scanner leitura = new Scanner(System.in);

        double media = 0;
        double nota = 0;
        int totalDeNotas = 0;

        // "i = 0" onde o laço de repetição começa. "i < 5" até onde o laço vai se repetir (começa em 0). "i++" quantidade que vai ser incrementada a cada repetição.
        while (nota != -1) {
            System.out.println("Digite sua nota para o filme ou -1 para encerrar: ");
            nota = leitura.nextDouble();

            if (nota != -1) {
                media += nota;
                totalDeNotas++;
            }
        }

        double avaliacao = (media / totalDeNotas) / 2;

        if (nota == -1) {
            if (totalDeNotas > 1) {
                System.out.println("Avaliação: " + avaliacao);
            } else {
                System.out.println("Laço encerrado!");
            }
        }
    }
}