public class EmisorBoleta extends EmisorComprobante {

    @Override
    protected Comprobante crearComprobante() {
        return new Boleta();
    }
}

class Boleta implements Comprobante {

    @Override
    public void emitir(String rucCliente, double monto) {
        System.out.println("-> [XML Boleta] Generando estructura UBL 2.1 con DNI/RUC receptor: " + rucCliente);
        System.out.println("   Aplicando validaciones de consumo final. Total a cobrar: S/ " + monto);
    }

    @Override
    public String tipo() {
        return "Boleta de Venta Electrónica";
    }
}
