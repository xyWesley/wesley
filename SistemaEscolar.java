import java.util.Scanner;

public class SistemaEscolar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] notas = new double[8]; // 8 notas do ano
        double[] mediasBimestrais = new double[4]; // 4 bimestres
        double[] mediasSemestrais = new double[2]; // 2 semestres
        double mediaFinal;

        System.out.println("=== Sistema Escolar ===");
        
        // Entrada das notas
        for (int i = 0; i < notas.length; i++) {
            System.out.print("Digite a " + (i+1) + "ª nota: ");
            notas[i] = sc.nextDouble();
        }

        // Cálculo das médias bimestrais
        int idx = 0;
        for (int i = 0; i < 4; i++) {
            mediasBimestrais[i] = (notas[idx] + notas[idx+1]) / 2.0;
            idx += 2;
        }

        // Cálculo das médias semestrais
        mediasSemestrais[0] = (mediasBimestrais[0] + mediasBimestrais[1]) / 2.0;
        mediasSemestrais[1] = (mediasBimestrais[2] + mediasBimestrais[3]) / 2.0;

        // Cálculo da média final
        mediaFinal = (mediasSemestrais[0] + mediasSemestrais[1]) / 2.0;

        // Exibindo resultados
        System.out.println("\n--- Resultados ---");
        for (int i = 0; i < 4; i++) {
            System.out.printf("Média do %dº bimestre: %.2f\n", (i+1), mediasBimestrais[i]);
        }

        for (int i = 0; i < 2; i++) {
            System.out.printf("Média do %dº semestre: %.2f\n", (i+1), mediasSemestrais[i]);
        }

        System.out.printf("Média final anual: %.2f\n", mediaFinal);

        sc.close();
    }
}
