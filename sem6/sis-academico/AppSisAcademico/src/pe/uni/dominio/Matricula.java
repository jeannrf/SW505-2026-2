package pe.uni.dominio;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.OptionalDouble;
import pe.uni.excepciones.ValidacionException;

/**
 * ADT mutable: matrícula de un alumno en un curso, dictado por un docente, en un periodo.
 *
 * Función de abstracción: representa la inscripción del alumno en el curso durante
 * el periodo, con su estado actual y la lista de notas obtenidas.
 *
 * Invariante de representación:
 *   id > 0; alumno, periodo, curso, docente, fecha y estado no nulos;
 *   solo hay notas si la matrícula estuvo ACTIVA al registrarlas.
 *
 * Expone consultas propias (codigoCurso, nombreCurso, ...) para que los clientes
 * no naveguen por sus partes internas (Ley de Demeter).
 *
 * @author JHERENCIA
 */
public class Matricula {

    private final int id;
    private final Alumno alumno;
    private final Periodo periodo;
    private final Curso curso;
    private final Docente docente;
    private final LocalDate fecha;
    private final List<Nota> notas = new ArrayList<>();
    private EstadoMatricula estado;

    public Matricula(int id, Alumno alumno, Periodo periodo, Curso curso, Docente docente) {
        if (id <= 0) {
            throw new ValidacionException("El id de la matrícula debe ser positivo");
        }
        Validar.noNulo(alumno, "El alumno es obligatorio");
        Validar.noNulo(periodo, "El periodo es obligatorio");
        Validar.noNulo(curso, "El curso es obligatorio");
        Validar.noNulo(docente, "El docente es obligatorio");
        if (!curso.activo()) {
            throw new ValidacionException("No se puede matricular en un curso inactivo: " + curso.codigo());
        }
        this.id = id;
        this.alumno = alumno;
        this.periodo = periodo;
        this.curso = curso;
        this.docente = docente;
        this.fecha = LocalDate.now();
        this.estado = EstadoMatricula.ACTIVA;
    }

    // ---------- Consultas (Query) ----------

    public int id() {
        return id;
    }

    public LocalDate fecha() {
        return fecha;
    }

    public EstadoMatricula estado() {
        return estado;
    }

    public String codigoAlumno() {
        return alumno.codigo();
    }

    public String nombreAlumno() {
        return alumno.nombreCompleto();
    }

    public String codigoCurso() {
        return curso.codigo();
    }

    public String nombreCurso() {
        return curso.nombre();
    }

    public int creditosCurso() {
        return curso.creditos();
    }

    public String codigoDocente() {
        return docente.codigo();
    }

    public String nombreDocente() {
        return docente.nombreCompleto();
    }

    public String codigoPeriodo() {
        return periodo.codigo();
    }

    public String descripcionPeriodo() {
        return periodo.descripcion();
    }

    public boolean perteneceAlAlumno(String codigoAlumno) {
        return alumno.codigo().equals(codigoAlumno);
    }

    public boolean esDelPeriodo(String codigoPeriodo) {
        return periodo.codigo().equals(codigoPeriodo);
    }

    public boolean estaActiva() {
        return estado == EstadoMatricula.ACTIVA;
    }

    public boolean esEquivalente(String codigoAlumno, String codigoCurso, String codigoPeriodo) {
        return perteneceAlAlumno(codigoAlumno)
                && curso.codigo().equals(codigoCurso)
                && esDelPeriodo(codigoPeriodo);
    }

    /** Copia de solo lectura: el cliente no puede romper el invariante modificando la lista. */
    public List<Nota> notas() {
        return Collections.unmodifiableList(notas);
    }

    public OptionalDouble promedio() {
        return notas.stream().mapToDouble(Nota::calificacion).average();
    }

    // ---------- Comandos (Command) ----------

    public void registrarNota(Nota nota) {
        Validar.noNulo(nota, "La nota es obligatoria");
        if (!estado.permiteCalificaciones()) {
            throw new ValidacionException(
                    "No se pueden registrar notas en una matrícula " + estado.descripcion());
        }
        notas.add(nota);
    }

    public void retirar() {
        cambiarEstadoDesdeActiva(EstadoMatricula.RETIRADA, "retirar");
    }

    public void anular() {
        cambiarEstadoDesdeActiva(EstadoMatricula.ANULADA, "anular");
    }

    private void cambiarEstadoDesdeActiva(EstadoMatricula nuevoEstado, String accion) {
        if (!estaActiva()) {
            throw new ValidacionException("Solo se puede " + accion + " una matrícula activa");
        }
        this.estado = nuevoEstado;
    }
}
