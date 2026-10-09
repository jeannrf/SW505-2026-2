package pe.uni.dominio;

import pe.uni.excepciones.ValidacionException;

/**
 * Validaciones reutilizables del dominio (evita duplicar los mismos if en cada ADT).
 */
final class Validar {

    private Validar() {
    }

    static void textoObligatorio(String valor, String mensaje) {
        if (valor == null || valor.isBlank()) {
            throw new ValidacionException(mensaje);
        }
    }

    static void noNulo(Object valor, String mensaje) {
        if (valor == null) {
            throw new ValidacionException(mensaje);
        }
    }
}
