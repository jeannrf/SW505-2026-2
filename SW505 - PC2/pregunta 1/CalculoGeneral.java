public class CalculoGeneral implements EstrategiaCalculoTributario {

    private static final double TASA_IGV = 0.18;
    private static final double TASA_PERCEPCION = 0.02;

    @Override
    public double calcular(double base) {
        double subtotalConIgv = base * (1.0 + TASA_IGV);
        double percepcion = subtotalConIgv * TASA_PERCEPCION;
        return subtotalConIgv + percepcion;
    }
}
