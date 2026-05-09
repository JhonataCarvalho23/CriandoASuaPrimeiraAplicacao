public class Exercicios1 {
    public static void main(String[] args) {

        // Média das notas
        System.out.println("--- Média das notas ---");
        double mediaDasNotas = (6.8 + 8.9) / 2;
        System.out.println("A média das duas notas é: " + mediaDasNotas);
        int mediaArredondada = (int) mediaDasNotas;
        System.out.println("A média arrendondada das notas é: " + mediaArredondada);


        // Conversão do tipo da variável
        System.out.println("--- Conversão do tipo da variável ---");
        double numDecimal = 23.6;
        int numInteiro = (int) numDecimal;

        System.out.println("Casting de double para int: " + numInteiro);


        // Juntando char com string
        System.out.println("--- Juntando char com string ---");
        char letra = 'A';
        String palavra = "zul";
        System.out.println(letra + palavra);


        // Multiplicação entre double e int
        System.out.println("--- Multiplicação entre double e int ---");
        double precoProduto = 27.4;
        int quantidade = 3;
        double total = precoProduto * quantidade;
        String mensagem = "O preço total da compra é: " + total;
        System.out.println(mensagem);


        // Conversão de dólar em reais
        System.out.println("--- Conversão de dólar em reais ---");

        double valorEmDolares = 36.7;
        double taxaDeConversao  = 4.94;
        double valorEmReais = valorEmDolares * taxaDeConversao;

        String resultado = "O valor de " + valorEmDolares + " dolares é igual a " + valorEmReais + " em reais!";

        System.out.println(resultado);


        // Aplicando desconto
        System.out.println("--- Aplicando desconto ---");

        double precoOriginal = 372.4;
        double percentualDesconto = 8.0;
        double valorDoDesconto = (percentualDesconto / 100.0) * precoOriginal;
        double novoPreco = precoOriginal - valorDoDesconto;


        System.out.println("Preço original: " + precoOriginal);
        System.out.println("Desconto: " + valorDoDesconto);
        System.out.println("Preço com desconto: " + novoPreco);
    }
}