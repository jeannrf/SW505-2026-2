public class Factura {

    private EstrategiaCalculoTributario estrategia;

    public Factura(EstrategiaCalculoTributario estrategia) {
        this.estrategia = estrategia;
    }

    public void setEstrategia(EstrategiaCalculoTributario estrategia) {
        this.estrategia = estrategia;
    }

    public double total(double base) {
        return this.estrategia.calcular(base);
    }
}
