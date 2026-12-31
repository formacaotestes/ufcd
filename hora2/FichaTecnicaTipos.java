package hora2;

public class FichaTecnicaTipos {
    public static void main(String[] args) {
        // Constante (nao pode ser alterada depois de definida)
        final double TAXA_IVA = 0.23;

        // Os 8 tipos primitivos do Java
        byte versaoSistema = 2;
        short anoLetivo = 2026;
        int cargaHoraria = 50;
        long codigoReferencia = 2026_0789_0001L;

        float pesoManualKg = 0.45f;
        double precoBase = 150.00;

        char categoriaCurso = 'B';
        boolean inscricoesAbertas = true;

        // Inferencia de tipo local (var) e String (tipo de referencia)
        var designacao = "UFCD 0789 - Fundamentos de Linguagem JAVA";
        var precoComIva = precoBase + (precoBase * TAXA_IVA);

        // Saida formatada na consola
        System.out.println("=== FICHA TECNICA DA FORMACAO ===");
        System.out.println("Designacao: " + designacao);
        System.out.println("Ano / Versao: " + anoLetivo + " (v" + versaoSistema + ")");
        System.out.println("Codigo Referencia: " + codigoReferencia);
        System.out.println("Carga Horaria: " + cargaHoraria + " horas");
        System.out.println("Categoria: " + categoriaCurso);
        System.out.println("Peso do Manual (kg): " + pesoManualKg);
        System.out.println("Preco Base: " + precoBase + " EUR");
        System.out.println("Preco com IVA (23%): " + precoComIva + " EUR");
        System.out.println("Inscricoes Abertas: " + inscricoesAbertas);
    }
}

