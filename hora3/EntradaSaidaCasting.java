package hora3;
import java.util.Locale;
import java.util.Scanner;

public class EntradaSaidaCasting {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        leitor.useLocale(Locale.of("pt", "PT"));;

        System.out.print("Nome do formando: ");
        String nome = leitor.nextLine().trim();

        System.out.print("Modulos concluidos (inteiro): ");
        int modulosConcluidos = leitor.nextInt();
        leitor.nextLine(); // consome a quebra de linha pendente apos nextInt()

        System.out.print("Horas acumuladas (ex.: 12,5): ");
        String entradaHoras = leitor.nextLine().trim().replace(',', '.');
        double horasAcumuladas = Double.parseDouble(entradaHoras);

        // Widening casting (int -> double) e narrowing casting (double -> int)
        double modulosComoDouble = modulosConcluidos;
        int horasTruncadas = (int) horasAcumuladas;

        System.out.println();
        System.out.println("=== RESUMO INTERATIVO ===");
        System.out.printf("Formando: %s%n", nome);
        System.out.printf("Modulos concluidos: %d (em double: %.1f)%n", modulosConcluidos, modulosComoDouble);
        System.out.printf("Horas acumuladas: %.2f h (parte inteira truncada: %d h)%n", horasAcumuladas, horasTruncadas);

        leitor.close();
    }
 
}
