import java.util.Scanner;

public class Main { // Classe renomeada para Main

    public static void main(String[] args) {
        // Objeto Scanner para receber a entrada do usuário
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- Conversor de Temperatura ---");
        System.out.print("Digite a temperatura em graus Celsius (°C): ");

        // Verifica se a entrada é um número
        while (!scanner.hasNextDouble()) {
            System.out.println("Entrada inválida. Por favor, digite um número para a temperatura:");
            scanner.next(); // Descarta a entrada inválida
            System.out.print("Digite a temperatura em graus Celsius (°C): ");
        }

        // 1. Recebe a temperatura em Celsius
        double celsius = scanner.nextDouble();

        // 2. Cálculo da conversão para Fahrenheit
        // Fórmula: Fahrenheit (°F) = (Celsius (°C) × 9/5) + 32
        double fahrenheit = (celsius * 9.0 / 5.0) + 32.0; // Usando 9.0/5.0 para garantir divisão de ponto flutuante

        // 3. Cálculo da conversão para Kelvin
        // Fórmula: Kelvin (K) = Celsius (°C) + 273.15
        double kelvin = celsius + 273.15;

        // 4. Apresentação dos Resultados
        System.out.println("\n--- RESULTADOS DA CONVERSÃO ---");
        System.out.printf("Temperatura em Celsius: %.2f °C\n", celsius);
        System.out.printf("Temperatura em Fahrenheit: %.2f °F\n", fahrenheit);
        System.out.printf("Temperatura em Kelvin: %.2f K\n", kelvin);

        // Fecha o Scanner
        scanner.close();
    }
}