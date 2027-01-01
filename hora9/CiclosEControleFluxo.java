package hora9;

import java.util.Scanner;

public class CiclosEControleFluxo {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        // 1. Ciclo for contado com continue e break
        System.out.println("=== 1. CICLO FOR (1 A 6) ===");
        for (int passo = 1; passo <= 6; passo++) {
            if (passo == 3) {
                System.out.println("Passo 3 ignorado com continue.");
                continue;
            }
            if (passo == 6) {
                System.out.println("Passo 6 atinge limite: break.");
                //break;
            }
            System.out.printf("A executar passo %d%n", passo);
        }

        // 2. Ciclo while para validar uma entrada numerica positiva
        int quantidade = 0;
        System.out.println();
        System.out.println("=== 2. CICLO WHILE (VALIDACAO DE ENTRADA) ===");
        while (quantidade <= 0) {
            System.out.print("Introduza uma quantidade positiva (maior que 0): ");
            quantidade = Integer.parseInt(leitor.nextLine().trim());
            if (quantidade <= 0) {
                System.out.println("Valor invalido. Tente novamente.");
            }
        }
        System.out.printf("Quantidade aceite: %d%n", quantidade);

        // 3. Ciclo do-while para menu repetitivo ate escolher 0 para sair
        int opcao;
        System.out.println();
        System.out.println("=== 3. CICLO DO-WHILE (MENU) ===");
        do {
            System.out.println("1 - Mostrar resumo | 2 - Simular alerta | 0 - Sair");
            System.out.print("Escolha uma opcao: ");
            opcao = Integer.parseInt(leitor.nextLine().trim());

            if (opcao == 1) {
                System.out.printf("Resumo ativo com quantidade = %d%n", quantidade);
            } else if (opcao == 2) {
                System.out.println("Alerta simulado: verificacao concluida.");
            } else if (opcao != 0) {
                System.out.println("Opcao desconhecida.");
            }
        } while (opcao != 0);

        System.out.println("Programa encerrado com seguranca.");
        leitor.close();
    }

}
