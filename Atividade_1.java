import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        // Objeto Scanner para receber as entradas do usuário
        Scanner scanner = new Scanner(System.in);

        // Array para armazenar as 8 notas anuais
        double[] notas = new double[8];

        System.out.println("--- Sistema de Cálculo de Médias Escolares ---");

        // Loop para receber as 8 notas
        for (int i = 0; i < 8; i++) {
            int bimestre = (i / 2) + 1; // Calcula o bimestre (1º ao 4º)
            int notaNum = (i % 2) + 1; // Calcula o número da nota dentro do bimestre (1 ou 2)

            System.out.printf("Digite a %dª nota do %dº Bimestre: ", notaNum, bimestre);
            // Garante que a entrada seja um número
            while (!scanner.hasNextDouble()) {
                System.out.println("Entrada inválida. Por favor, digite um número:");
                scanner.next(); // Descarta a entrada inválida
            }
            notas[i] = scanner.nextDouble();
        }

        // 1. Cálculo das Médias Bimestrais
        // Notas: [n1, n2, n3, n4, n5, n6, n7, n8]
        double mediaBimestre1 = (notas[0] + notas[1]) / 2.0;
        double mediaBimestre2 = (notas[2] + notas[3]) / 2.0;
        double mediaBimestre3 = (notas[4] + notas[5]) / 2.0;
        double mediaBimestre4 = (notas[6] + notas[7]) / 2.0;

        // 2. Cálculo das Médias Semestrais
        double mediaSemestre1 = (mediaBimestre1 + mediaBimestre2) / 2.0;
        double mediaSemestre2 = (mediaBimestre3 + mediaBimestre4) / 2.0;

        // 3. Cálculo da Média Final
        double mediaFinal = (mediaSemestre1 + mediaSemestre2) / 2.0;

        // 4. Apresentação dos Resultados
        System.out.println("\n--- RESULTADOS ---");
        System.out.printf("1º Bimestre: %.1f\n", mediaBimestre1);
        System.out.printf("2º Bimestre: %.1f\n", mediaBimestre2);
        System.out.printf("1º Semestre: %.1f\n", mediaSemestre1);
        System.out.println("----------------------");
        System.out.printf("3º Bimestre: %.1f\n", mediaBimestre3);
        System.out.printf("4º Bimestre: %.1f\n", mediaBimestre4);
        System.out.printf("2º Semestre: %.1f\n", mediaSemestre2);
        System.out.println("-----------------------");
        System.out.printf("Média Final: %.1f\n", mediaFinal);

        // Fecha o Scanner
        scanner.close();
    }
}