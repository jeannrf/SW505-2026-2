package pe.uni.servicio;

import java.util.List;
import java.util.OptionalDouble;
import pe.uni.dominio.Alumno;
import pe.uni.dominio.Curso;
import pe.uni.dominio.Docente;
import pe.uni.dominio.Matricula;
import pe.uni.dominio.Nota;
import pe.uni.dominio.Periodo;
import pe.uni.excepciones.ValidacionException;
import pe.uni.repositorio.MatriculaRepositorio;
import pe.uni.repositorio.Repositorio;

/**
 * Fachada (patrón Facade) con los casos de uso del sistema académico.
 * La vista solo conversa con esta clase; no conoce los repositorios.
 */
public class SistemaAcademico {

    private final Repositorio<Alumno, String> alumnos;
    private final Repositorio<Docente, String> docentes;
    private final Repositorio<Curso, String> cursos;
    private final Repositorio<Periodo, String> periodos;
    private final MatriculaRepositorio matriculas;

    public SistemaAcademico(
            Repositorio<Alumno, String> alumnos,
            Repositorio<Docente, String> docentes,
            Repositorio<Curso, String> cursos,
            Repositorio<Periodo, String> periodos,
            MatriculaRepositorio matriculas) {
        this.alumnos = alumnos;
        this.docentes = docentes;
        this.cursos = cursos;
        this.periodos = periodos;
        this.matriculas = matriculas;
    }

    // ---------- Comandos ----------

    public void registrarAlumno(Alumno alumno) {
        alumnos.guardar(alumno);
    }

    public void registrarDocente(Docente docente) {
        docentes.guardar(docente);
    }

    public void registrarCurso(Curso curso) {
        cursos.guardar(curso);
    }

    public void registrarPeriodo(Periodo periodo) {
        periodos.guardar(periodo);
    }

    public Matricula matricular(String codigoAlumno, String codigoPeriodo,
                                String codigoCurso, String codigoDocente) {
        Alumno alumno = buscarAlumno(codigoAlumno);
        Periodo periodo = buscar(periodos, codigoPeriodo, "periodo");
        Curso curso = buscar(cursos, codigoCurso, "curso");
        Docente docente = buscar(docentes, codigoDocente, "docente");

        if (matriculas.existeActiva(codigoAlumno, codigoCurso, codigoPeriodo)) {
            throw new ValidacionException("El alumno ya tiene una matrícula activa en "
                    + codigoCurso + " para el periodo " + codigoPeriodo);
        }
        Matricula matricula = new Matricula(matriculas.siguienteId(), alumno, periodo, curso, docente);
        matriculas.guardar(matricula);
        return matricula;
    }

    public void registrarNota(int idMatricula, double calificacion) {
        buscarMatricula(idMatricula).registrarNota(new Nota(calificacion));
    }

    // ---------- Consultas ----------

    public List<Alumno> listarAlumnos() {
        return alumnos.listarTodos();
    }

    public List<Docente> listarDocentes() {
        return docentes.listarTodos();
    }

    public List<Curso> listarCursos() {
        return cursos.listarTodos();
    }

    public List<Matricula> listarMatriculasPorPeriodo(String codigoPeriodo) {
        buscar(periodos, codigoPeriodo, "periodo");
        return matriculas.listarPorPeriodo(codigoPeriodo);
    }

    public Alumno buscarAlumno(String codigoAlumno) {
        return buscar(alumnos, codigoAlumno, "alumno");
    }

    public List<Matricula> historialDeAlumno(String codigoAlumno) {
        buscarAlumno(codigoAlumno);
        return matriculas.listarPorAlumno(codigoAlumno);
    }

    public Matricula buscarMatricula(int idMatricula) {
        return matriculas.buscarPorId(idMatricula)
                .orElseThrow(() -> new ValidacionException("No existe la matrícula con id " + idMatricula));
    }

    public OptionalDouble promedioDeMatricula(int idMatricula) {
        return buscarMatricula(idMatricula).promedio();
    }

    private static <T> T buscar(Repositorio<T, String> repositorio, String codigo, String entidad) {
        return repositorio.buscarPorId(codigo)
                .orElseThrow(() -> new ValidacionException("No existe el " + entidad + " con código " + codigo));
    }
}
