package hora7;

public class CondicoesLogicas {
        public static void main(String[] args) {
            int idade = 24;
            boolean temInscricaoAtiva = true;
        boolean contaBloqueada = false;
                double mediaAvaliacoes = 15.5;
        int faltas = 2;
        int limiteFaltas = 5;

        // Condicao composta com E logico (&&) e negacao (!)
        boolean podeAcederExame = (idade >= 18) && temInscricaoAtiva && !contaBloqueada;

        // Condicao composta com OU logico (||) e agrupamento com parenteses
        boolean elegivelAprovacaoDireta = (mediaAvaliacoes >= 14.0 && faltas <= limiteFaltas)
                || (mediaAvaliacoes >= 17.0 && faltas <= limiteFaltas + 1);

        // Demonstracao de curto-circuito seguro antes de divisao
        int quantidadeTurmas = 0;
        int totalInscritos = 60;
        boolean mediaPorTurmaAcimaDe20 = (quantidadeTurmas > 0) && ((totalInscritos / quantidadeTurmas) > 20);

        System.out.println("=== AVALIACAO DE CONDICOES LOGICAS ===");
        System.out.printf("Pode aceder a exame: %b%n", podeAcederExame);
        System.out.printf("Elegivel para aprovacao direta: %b%n", elegivelAprovacaoDireta);
        System.out.printf("Media por turma > 20 (com curto-circuito seguro): %b%n", mediaPorTurmaAcimaDe20);
        System.out.printf("Conta esta desbloqueada (!contaBloqueada): %b%n", !contaBloqueada);
    }

}
