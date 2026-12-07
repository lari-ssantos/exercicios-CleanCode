public class CalculadoraPedido {

    public static final double VALOR_MINIMO_DESCONTO = 200.0;
    public static final double PERCENTUAL_DESCONTO = 0.10;
    public static final double TAXA_ENTREGA = 15.0;

    public static double calcularTotal(double valor) {
        if (valor > VALOR_MINIMO_DESCONTO) {
            return valor - (valor * PERCENTUAL_DESCONTO);
        }
        return valor + TAXA_ENTREGA;
    }
}
