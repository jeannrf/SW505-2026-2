public class EmisorNotaCredito extends EmisorComprobante {

    @Override
    protected Comprobante crearComprobante() {
        return new NotaCredito();
    }
}

class NotaCredito implements Comprobante {

    @Override
    public void emitir(String rucCliente, double monto) {
        System.out.println("-> [XML Nota de Crédito] Referenciando comprobante de origen para RUC: " + rucCliente);
        System.out.println("   Aplicando motivo de anulación/descuento por monto de ajuste: S/ " + monto);
    }

    @Override
    public String tipo() {
        return "Nota de Crédito Electrónica";
    }
}
