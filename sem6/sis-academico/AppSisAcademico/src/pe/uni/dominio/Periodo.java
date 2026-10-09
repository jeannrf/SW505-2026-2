package pe.uni.dominio;

/**
 * ADT inmutable que representa a un periodo académico (ej. 2026-2).
 * Invariante: codigo y descripcion no vacíos.
 *
 * @author JHERENCIA
 */
public record Periodo(
        String codigo,
        String descripcion) {

    public Periodo {
        Validar.textoObligatorio(codigo, "El código del periodo es obligatorio");
        Validar.textoObligatorio(descripcion, "La descripción del periodo es obligatoria");
    }
}
