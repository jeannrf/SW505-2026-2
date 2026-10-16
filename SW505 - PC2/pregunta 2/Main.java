import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {
        Contrato contratoObligatorio = new Contrato.Builder("CTR-2026-001", "Soluciones Tecnológicas SAC", 48500.0)
                .build();

        System.out.println("1. Solo obligatorios: " + contratoObligatorio);

        Contrato contratoCompleto = new Contrato.Builder("CTR-2026-002", "Consorcio Vial Nacional", 1850000.0)
                .fechaFirma(LocalDate.of(2026, 10, 15))
                .vigenciaDias(365)
                .clausulaPenalidad(true)
                .observaciones("Penalidad del 1% diario por retraso en entrega de obra y garantía extendida.")
                .build();

        System.out.println("2. Todos los campos: " + contratoCompleto);
    }
}
