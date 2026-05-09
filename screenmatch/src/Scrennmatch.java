public class Scrennmatch {
    public static void main(String[] args) {
        System.out.println("Esse é o Screen Match");

        String nomeDoFilme = "A Paixão de Cristo";
        int anoDeLancamento = 2004;
        String sinopse = "A Paixão de Cristo (2004), dirigido por Mel Gibson, narra as últimas 12 horas de Jesus Cristo. O filme foca intensamente no sofrimento físico e espiritual, começando com a traição de Judas no Getsêmani, passando pela brutal flagelação romana, o julgamento por Pôncio Pilatos, a via crucis, e finalizando com a crucificação e morte de Jesus.";
        double notasDoFilme = (7 + 6.4 + 9.8 + 10 + 5) / 5;
        boolean incluidoNoPlano = true;

        System.out.println("Filme: " + nomeDoFilme);
        System.out.println("Ano de lançamento: " + anoDeLancamento);
        System.out.println("Sinopse: " + sinopse);

        int classificacao = (int) (notasDoFilme / 2);
        System.out.println("Nota do filme: " + classificacao);

    }
}