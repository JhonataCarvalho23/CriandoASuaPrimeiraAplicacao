public class Condicao {
    public static void main(String[] args) {

        int anoDeLancamento = 2004;
        boolean incluidoNoPlano = true;
        double notasDoFilme = (7 + 6.4 + 9.8 + 10 + 5) / 5;
        String tipoPlano = "plus";

        if (anoDeLancamento > 2020) { // se ano de lançamento for maior que 2020
            System.out.println("Filme recente!"); // exiba essa mensagem
        } else {  // se não for maior que 2020
            System.out.println("Filme antigo!"); // exiba essa menssagem
        }

        if (incluidoNoPlano || tipoPlano.equals("plus")) {  // se o filme estiver incluido no plano do usuário OU o tipo do plano dele for "plus"
            System.out.println("Filme liberado!"); // exiba essa menssagem
        } else { //se não
            System.out.println("Filme não liberado"); // exiba essa menssagem
        }
    }
}