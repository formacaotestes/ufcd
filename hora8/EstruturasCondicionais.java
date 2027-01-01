package hora8;

import java.util.Scanner;

public class EstruturasCondicionais {
      public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.print("Nota final (0 a 20): ");
        String entradaNota = leitor.nextLine().trim().replace(',', '.');
        double nota = Double.parseDouble(entradaNota);

        // 1. Validacao inicial (guard clause) + cadeia if / else if / else
        String classificacao;
        if (nota < 0 || nota > 20) {
            classificacao = "Invalida (deve estar entre 0 e 20)";
        } else if (nota >= 18) {
            classificacao = "Excelente";
        } else if (nota >= 14) {
            classificacao = "Bom";
        } else if (nota >= 9.5) {
            classificacao = "Suficiente";
        } else {
            classificacao = "Insuficiente";
        }

        // 2. Operador ternario para decisao binaria simples
        String estadoAprovacao = (nota >= 9.5 && nota <= 20) ? "Aprovado" : "Nao Aprovado";

        System.out.print("Codigo da modalidade (1-Presencial, 2-Online, 3-Hibrido): ");
        int modalidade = Integer.parseInt(leitor.nextLine().trim());

        // 3. Expressao switch moderna com seta (->) e bloco com yield
        String descricaoModalidade = switch (modalidade) {
            case 1 -> "Presencial em sala";
            case 2 -> "Online sincrono";
            case 3 -> {
                String info = "Hibrido (sala + sessoes remotas)";
                yield info;
            }
            default -> "Modalidade desconhecida";
        };

        System.out.println();
        System.out.println("=== RESULTADO DA AVALIACAO ===");
        System.out.printf("Nota: %.2f | Classificacao: %s%n", nota, classificacao);
        System.out.printf("Estado: %s%n", estadoAprovacao);
        System.out.printf("Modalidade: %s%n", descricaoModalidade);

        leitor.close();
    }
  
}
