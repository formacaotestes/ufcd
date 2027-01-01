package hora4;

public class DiagnosticoErros {
    public static void main(String[] args) {
        String textoHoras = "50";
        int cargaHoraria = Integer.parseInt(textoHoras.trim());

        double valorBruto = 120.75;
        int valorSemDecimais = (int) valorBruto;

        System.out.println("=== DIAGNOSTICO E BOAS PRATICAS ===");
        System.out.println("Carga horaria convertida: " + cargaHoraria + " h");
        System.out.println("Valor bruto original: " + valorBruto + " EUR");
        System.out.println("Valor truncado para inteiro: " + valorSemDecimais + " EUR");
    }

}
