package pe.uni.dominio;

/**
 * Estados posibles de una matrícula.
 *
 * @author JHERENCIA
 */
public enum EstadoMatricula {
    ACTIVA("ACTIVA"),
    CANCELADA("CANCELADA"),
    RETIRADA("RETIRADA"),
    ANULADA("ANULADA");

    private final String descripcion;

    EstadoMatricula(String descripcion) {
        this.descripcion = descripcion;
    }

    public String descripcion() {
        return descripcion;
    }

    public boolean permiteCalificaciones() {
        return this == ACTIVA;
    }
}
