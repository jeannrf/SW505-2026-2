public class EmisorFactura extends EmisorComprobante {

    @Override
    protected Comprobante crearComprobante() {
        return new FacturaElectronica();
    }
}

class FacturaElectronica implements Comprobante {

    @Override
    public void emitir(String rucCliente, double monto) {
        System.out.println("-> [XML Factura] Generando comprobante con crédito fiscal. RUC receptor: " + rucCliente);
        System.out.println("   Desglosando Base Imponible, IGV (18%) y detracciones. Total: S/ " + monto);
    }

    @Override
    public String tipo() {
        return "Factura Electrónica";
    }
}
