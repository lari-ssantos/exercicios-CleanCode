public class exerc4 {
}

public class CalculoDeBonus {
    static final double TAXA_BONUS = 0.2;

    public static double calcularValor(double salarioBase) {
        double valorFinal = salarioBase * TAXA_BONUS;
        return valorFinal;
    }
}

