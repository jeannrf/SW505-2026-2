package pe.uni.dominio;

import pe.uni.excepciones.ValidacionException;

/**
 * Valor inmutable de una calificación en escala vigesimal.
 * Invariante: 0 <= calificacion <= 20.
 *
 * @author JHERENCIA
 */
public record Nota(double calificacion) {

    public static final double NOTA_MINIMA = 0;
    public static final double NOTA_MAXIMA = 20;
    private static final double NOTA_APROBATORIA = 10;

    public Nota {
        if (calificacion < NOTA_MINIMA || calificacion > NOTA_MAXIMA) {
            throw new ValidacionException("La calificación debe estar entre 0 y 20");
        }
    }

    public boolean esAprobatoria() {
        return calificacion >= NOTA_APROBATORIA;
    }
}
