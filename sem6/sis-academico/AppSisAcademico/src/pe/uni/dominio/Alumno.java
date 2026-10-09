package pe.uni.dominio;

import pe.uni.excepciones.ValidacionException;

/**
 * ADT inmutable que representa a un alumno.
 * Invariante: codigo, nombres, apellidos y carrera no vacíos; 15 <= edad <= 100.
 *
 * @author JHERENCIA
 */
public record Alumno(
        String codigo,
        String nombres,
        String apellidos,
        int edad,
        String carrera) {

    private static final int EDAD_MINIMA = 15;
    private static final int EDAD_MAXIMA = 100;

    public Alumno {
        Validar.textoObligatorio(codigo, "El código del alumno es obligatorio");
        Validar.textoObligatorio(nombres, "Los nombres del alumno son obligatorios");
        Validar.textoObligatorio(apellidos, "Los apellidos del alumno son obligatorios");
        Validar.textoObligatorio(carrera, "La carrera del alumno es obligatoria");
        if (edad < EDAD_MINIMA || edad > EDAD_MAXIMA) {
            throw new ValidacionException(
                    "La edad del alumno debe estar entre " + EDAD_MINIMA + " y " + EDAD_MAXIMA + " años");
        }
    }

    public String nombreCompleto() {
        return nombres + " " + apellidos;
    }
}
