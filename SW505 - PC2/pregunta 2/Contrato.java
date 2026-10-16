import java.time.LocalDate;

public final class Contrato {

    private final String codigo;
    private final String proveedor;
    private final double monto;

    private final LocalDate fechaFirma;
    private final int vigenciaDias;
    private final boolean clausulaPenalidad;
    private final String observaciones;

    private Contrato(Builder builder) {
        this.codigo = builder.codigo;
        this.proveedor = builder.proveedor;
        this.monto = builder.monto;
        this.fechaFirma = builder.fechaFirma;
        this.vigenciaDias = builder.vigenciaDias;
        this.clausulaPenalidad = builder.clausulaPenalidad;
        this.observaciones = builder.observaciones;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getProveedor() {
        return proveedor;
    }

    public double getMonto() {
        return monto;
    }

    public LocalDate getFechaFirma() {
        return fechaFirma;
    }

    public int getVigenciaDias() {
        return vigenciaDias;
    }

    public boolean isClausulaPenalidad() {
        return clausulaPenalidad;
    }

    public String getObservaciones() {
        return observaciones;
    }

    @Override
    public String toString() {
        return "Contrato {" +
                "codigo='" + codigo + '\'' +
                ", proveedor='" + proveedor + '\'' +
                ", monto=" + monto +
                ", fechaFirma=" + (fechaFirma != null ? fechaFirma : "No definida") +
                ", vigenciaDias=" + vigenciaDias +
                ", clausulaPenalidad=" + (clausulaPenalidad ? "Sí" : "No") +
                ", observaciones='" + (observaciones != null ? observaciones : "Ninguna") + '\'' +
                '}';
    }

    public static class Builder {

        private String codigo;
        private String proveedor;
        private double monto;

        private LocalDate fechaFirma = null;
        private int vigenciaDias = 0;
        private boolean clausulaPenalidad = false;
        private String observaciones = null;

        public Builder(String codigo, String proveedor, double monto) {
            this.codigo = codigo;
            this.proveedor = proveedor;
            this.monto = monto;
        }

        public Builder codigo(String codigo) {
            this.codigo = codigo;
            return this;
        }

        public Builder proveedor(String proveedor) {
            this.proveedor = proveedor;
            return this;
        }

        public Builder monto(double monto) {
            this.monto = monto;
            return this;
        }

        public Builder fechaFirma(LocalDate fechaFirma) {
            this.fechaFirma = fechaFirma;
            return this;
        }

        public Builder vigenciaDias(int vigenciaDias) {
            this.vigenciaDias = vigenciaDias;
            return this;
        }

        public Builder clausulaPenalidad(boolean clausulaPenalidad) {
            this.clausulaPenalidad = clausulaPenalidad;
            return this;
        }

        public Builder observaciones(String observaciones) {
            this.observaciones = observaciones;
            return this;
        }

        public Contrato build() {
            if (codigo == null || codigo.trim().isEmpty()) {
                throw new IllegalStateException("Error de validación: El 'codigo' del contrato no puede estar vacío.");
            }
            if (proveedor == null || proveedor.trim().isEmpty()) {
                throw new IllegalStateException("Error de validación: El 'proveedor' del contrato no puede estar vacío.");
            }
            if (monto <= 0) {
                throw new IllegalStateException("Error de validación: El 'monto' del contrato debe ser mayor a 0. Monto actual: " + monto);
            }
            return new Contrato(this);
        }
    }
}
