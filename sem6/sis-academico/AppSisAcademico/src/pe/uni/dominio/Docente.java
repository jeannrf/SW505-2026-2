package pe.uni.dominio;

/**
 * ADT inmutable que representa a un docente.
 * Invariante: todos los campos son textos no vacíos.
 *
 * @author JHERENCIA
 */
public record Docente(
        String codigo,
        String nombres,
        String apellidos,
        String especialidad) {

    public Docente {
        Validar.textoObligatorio(codigo, "El código del docente es obligatorio");
        Validar.textoObligatorio(nombres, "Los nombres del docente son obligatorios");
        Validar.textoObligatorio(apellidos, "Los apellidos del docente son obligatorios");
        Validar.textoObligatorio(especialidad, "La especialidad del docente es obligatoria");
    }

    public String nombreCompleto() {
        return nombres + " " + apellidos;
    }
}
