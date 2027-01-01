package hora5;

public class CalculosAritmeticos {
    public static void main(String[] args) {
        int totalEncomendas = 27;
        int capacidadeLote = 5;
        double valorUnitario = 19.50;
        double taxaDesconto = 0.10; // 10%

        int lotesCompletos = totalEncomendas / capacidadeLote;
        int unidadesRestantes = totalEncomendas % capacidadeLote;
        double mediaRealPorLote = (double) totalEncomendas / capacidadeLote;

        double subtotalBruto = totalEncomendas * valorUnitario;
        double valorDesconto = subtotalBruto * taxaDesconto;
        double totalLiquido = subtotalBruto - valorDesconto;

        // Demonstracao de precedencia com e sem parenteses
        int expressaoSemParenteses = 20 + 6 / 2 * 3;     // 6/2=3 -> 3*3=9 -> 20+9=29
        int expressaoComParenteses = (20 + 6) / 2 * 3;   // 26/2=13 -> 13*3=39

        System.out.println("=== CALCULOS ARITMETICOS EM JAVA ===");
        System.out.printf("Lotes completos: %d | Unidades restantes: %d%n", lotesCompletos, unidadesRestantes);
        System.out.printf("Media real por lote: %.2f%n", mediaRealPorLote);
        System.out.printf("Subtotal bruto: %.2f EUR | Desconto: %.2f EUR | Total liquido: %.2f EUR%n",
                subtotalBruto, valorDesconto, totalLiquido);
        System.out.printf("Precedencia (20 + 6 / 2 * 3): %d%n", expressaoSemParenteses);
        System.out.printf("Precedencia ((20 + 6) / 2 * 3): %d%n", expressaoComParenteses);
    }

}
