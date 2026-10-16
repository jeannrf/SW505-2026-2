public class CalculoRer implements EstrategiaCalculoTributario {

    private static final double TASA_IGV = 0.18;

    @Override
    public double calcular(double base) {
        return base * (1.0 + TASA_IGV);
    }
}
