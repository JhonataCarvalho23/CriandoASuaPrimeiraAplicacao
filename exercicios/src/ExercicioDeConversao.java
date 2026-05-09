public class ExercicioDeConversao {
    public static void main(String[] args) {

        double tempEmCelcius = 25.6;
        double tempEmFahrenheit = (tempEmCelcius * 1.8) + 32;
        int fahrenheit = (int) tempEmFahrenheit;

        String mensagem = String.format("A temperatura de %f Celsius é equivalente a %f Fahrenheit", tempEmCelcius, tempEmFahrenheit);

        System.out.println(mensagem);
        System.out.println("A temperatura em Fahrenheit inteira é: " + fahrenheit);
    }
}