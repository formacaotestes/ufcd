package hora6;

public class AtribuicaoEIncremento {

    public static void main(String[] args) {
        // 1. Operadores de atribuicao composta em gestao de stock e saldo
        int stock = 50;
        stock += 25; // reposicao de 25 unidades -> 75
        stock -= 10; // venda de 10 unidades -> 65

        double saldo = 100.00;
        saldo *= 1.10; // ajuste de 10% -> 110.00
        saldo /= 2;    // divisao de saldo -> 55.00

        int minutosTotais = 145;
        int horas = minutosTotais / 60;
        minutosTotais %= 60; // resto dos minutos -> 25

        // 2. Precedencia do lado direito e casting implicito na atribuicao composta
        int bonus = 10;
        bonus *= 2 + 3; // avalia (2 + 3) primeiro -> 10 * 5 = 50

        byte nivel = 10;
        nivel += 5; // casting implicito para byte -> 15

        // 3. Pre-incremento vs. Pos-incremento
        int senhaPre = 100;
        int chamadaPre = ++senhaPre; // incrementa primeiro (101), depois atribui (101)

        int senhaPos = 100;
        int chamadaPos = senhaPos++; // atribui primeiro (100), depois incrementa (101)

        // 4. Pre-decremento vs. Pos-decremento
        int tentativas = 3;
        int antes = tentativas--;    // 'antes' recebe 3, depois 'tentativas' passa a 2
        int agora = --tentativas;    // 'tentativas' passa a 1 primeiro, depois 'agora' recebe 1

        System.out.println("=== ATRIBUICAO COMPOSTA ===");
        System.out.printf("Stock final: %d unidades%n", stock);
        System.out.printf("Saldo final: %.2f EUR%n", saldo);
        System.out.printf("Tempo convertido: %dh %dmin%n", horas, minutosTotais);
        System.out.printf("Bonus (10 *= 2 + 3): %d%n", bonus);
        System.out.printf("Nivel (byte += 5): %d%n", nivel);

        System.out.println();
        System.out.println("=== PRE vs. POS INCREMENTO ===");
        System.out.printf("Pre (++senhaPre): chamada = %d | senha atual = %d%n", chamadaPre, senhaPre);
        System.out.printf("Pos (senhaPos++): chamada = %d | senha atual = %d%n", chamadaPos, senhaPos);

        System.out.println();
        System.out.println("=== PRE vs. POS DECREMENTO ===");
        System.out.printf("Pos (tentativas--): valor devolvido = %d%n", antes);
        System.out.printf("Pre (--tentativas): valor devolvido = %d | restantes = %d%n", agora, tentativas);
    }

}
