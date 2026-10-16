public abstract class EmisorComprobante {

    protected abstract Comprobante crearComprobante();

    public void procesar(String ruc, double monto) {
        Comprobante comprobante = crearComprobante();
        System.out.println("----------------------------------------------------------------");
        System.out.println("Iniciando procesamiento de: " + comprobante.tipo());
        comprobante.emitir(ruc, monto);
        System.out.println("Comprobante validado conforme a normativa SUNAT y enviado a OSE.");
    }
}
