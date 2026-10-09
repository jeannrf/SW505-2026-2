package pe.uni.dominio;

import pe.uni.excepciones.ValidacionException;

/**
 * ADT inmutable que representa a un curso.
 * Invariante: codigo y nombre no vacíos; creditos > 0.
 *
 * @author JHERENCIA
 */
public record Curso(
        String codigo,
        String nombre,
        int creditos,
        boolean activo) {

    public Curso {
        Validar.textoObligatorio(codigo, "El código del curso es obligatorio");
        Validar.textoObligatorio(nombre, "El nombre del curso es obligatorio");
        if (creditos <= 0) {
            throw new ValidacionException("El valor para créditos debe ser un valor mayor a cero");
        }
    }
}
