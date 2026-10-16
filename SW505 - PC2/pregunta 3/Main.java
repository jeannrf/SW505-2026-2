public class Main {

    public static void main(String[] args) {
        EmisorComprobante emisor;

        emisor = new EmisorBoleta();
        emisor.procesar("73456789", 120.50);

        emisor = new EmisorFactura();
        emisor.procesar("20601234567", 3540.00);

        emisor = new EmisorNotaCredito();
        emisor.procesar("20601234567", 500.00);
    }
}
