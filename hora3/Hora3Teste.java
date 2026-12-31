package hora3;

public class Hora3Teste {
    public static void main(String[] args) {
        String produto = "Caderno Tecnico";
        int quantidade = 3;
        double precoUnitario = 12.5;
        double total = quantidade * precoUnitario;

        System.out.printf("Produto: %s | Qtd: %d | Total: %.2f EUR%n", produto, quantidade, total);

    }
}