package pe.uni.controlador;

import java.util.List;
import java.util.Optional;
import pe.uni.dominio.Alumno;
import pe.uni.dominio.Curso;
import pe.uni.dominio.Docente;
import pe.uni.dominio.Matricula;
import pe.uni.dominio.Periodo;
import pe.uni.excepciones.ValidacionException;
import pe.uni.servicio.SistemaAcademico;
import pe.uni.vista.VistaConsola;

/**
 * Coordina la vista y el sistema: lee la opción, pide los datos y delega.
 * Cada opción es una función pequeña con un único propósito.
 */
public class ControladorMenu {

    private final SistemaAcademico sistema;
    private final VistaConsola vista;

    public ControladorMenu(SistemaAcademico sistema, VistaConsola vista) {
        this.sistema = sistema;
        this.vista = vista;
    }

    public void iniciar() {
        OpcionMenu opcion;
        do {
            mostrarMenu();
            opcion = leerOpcion();
            ejecutarConManejoDeErrores(opcion);
        } while (opcion != OpcionMenu.SALIR);
    }

    private void mostrarMenu() {
        vista.mostrarTitulo("SISTEMA ACADÉMICO");
        for (OpcionMenu opcion : OpcionMenu.values()) {
            vista.mostrarLinea(String.format("%2d. %s", opcion.numero(), opcion.texto()));
        }
    }

    private OpcionMenu leerOpcion() {
        while (true) {
            Optional<OpcionMenu> opcion = OpcionMenu.desdeNumero(vista.leerEntero("Seleccione una opción"));
            if (opcion.isPresent()) {
                return opcion.get();
            }
            vista.mostrarError("Opción no válida");
        }
    }

    /** Un único punto donde se capturan los errores de validación del dominio. */
    private void ejecutarConManejoDeErrores(OpcionMenu opcion) {
        try {
            ejecutar(opcion);
        } catch (ValidacionException e) {
            vista.mostrarError(e.getMessage());
        }
    }

    private void ejecutar(OpcionMenu opcion) {
        switch (opcion) {
            case REGISTRAR_ALUMNO -> registrarAlumno();
            case REGISTRAR_DOCENTE -> registrarDocente();
            case REGISTRAR_CURSO -> registrarCurso();
            case REGISTRAR_PERIODO -> registrarPeriodo();
            case MATRICULAR_ALUMNO -> matricularAlumno();
            case REGISTRAR_NOTA -> registrarNota();
            case LISTAR_ALUMNOS -> listarAlumnos();
            case LISTAR_DOCENTES -> listarDocentes();
            case LISTAR_CURSOS -> listarCursos();
            case LISTAR_MATRICULAS_POR_PERIODO -> listarMatriculasPorPeriodo();
            case VER_HISTORIAL_ALUMNO -> verHistorialAlumno();
            case VER_PROMEDIO_MATRICULA -> verPromedioMatricula();
            case SALIR -> vista.mostrarLinea("Hasta luego.");
        }
    }

    // ---------- Registros ----------

    private void registrarAlumno() {
        vista.mostrarTitulo("REGISTRAR ALUMNO");
        Alumno alumno = new Alumno(
                vista.leerTexto("Código"),
                vista.leerTexto("Nombres"),
                vista.leerTexto("Apellidos"),
                vista.leerEntero("Edad"),
                vista.leerTexto("Carrera"));
        sistema.registrarAlumno(alumno);
        vista.mostrarExito("Alumno registrado: " + alumno.nombreCompleto());
    }

    private void registrarDocente() {
        vista.mostrarTitulo("REGISTRAR DOCENTE");
        Docente docente = new Docente(
                vista.leerTexto("Código"),
                vista.leerTexto("Nombres"),
                vista.leerTexto("Apellidos"),
                vista.leerTexto("Especialidad"));
        sistema.registrarDocente(docente);
        vista.mostrarExito("Docente registrado: " + docente.nombreCompleto());
    }

    private void registrarCurso() {
        vista.mostrarTitulo("REGISTRAR CURSO");
        Curso curso = new Curso(
                vista.leerTexto("Código"),
                vista.leerTexto("Nombre"),
                vista.leerEntero("Créditos"),
                vista.leerSiNo("¿Curso activo?"));
        sistema.registrarCurso(curso);
        vista.mostrarExito("Curso registrado: " + curso.nombre());
    }

    private void registrarPeriodo() {
        vista.mostrarTitulo("REGISTRAR PERÍODO");
        Periodo periodo = new Periodo(
                vista.leerTexto("Código (ej. 2026-2)"),
                vista.leerTexto("Descripción"));
        sistema.registrarPeriodo(periodo);
        vista.mostrarExito("Período registrado: " + periodo.codigo());
    }

    private void matricularAlumno() {
        vista.mostrarTitulo("MATRICULAR ALUMNO");
        Matricula matricula = sistema.matricular(
                vista.leerTexto("Código del alumno"),
                vista.leerTexto("Código del período"),
                vista.leerTexto("Código del curso"),
                vista.leerTexto("Código del docente"));
        vista.mostrarExito("Matrícula registrada con id " + matricula.id());
    }

    private void registrarNota() {
        vista.mostrarTitulo("REGISTRAR NOTA");
        int idMatricula = vista.leerEntero("Id de la matrícula");
        double calificacion = vista.leerDecimal("Calificación (0-20)");
        sistema.registrarNota(idMatricula, calificacion);
        vista.mostrarExito("Nota registrada en la matrícula " + idMatricula);
    }

    // ---------- Consultas ----------

    private void listarAlumnos() {
        vista.mostrarTitulo("LISTA DE ALUMNOS");
        vista.mostrarAlumnos(sistema.listarAlumnos());
    }

    private void listarDocentes() {
        vista.mostrarTitulo("LISTA DE DOCENTES");
        vista.mostrarDocentes(sistema.listarDocentes());
    }

    private void listarCursos() {
        vista.mostrarTitulo("LISTA DE CURSOS");
        vista.mostrarCursos(sistema.listarCursos());
    }

    private void listarMatriculasPorPeriodo() {
        vista.mostrarTitulo("MATRÍCULAS POR PERÍODO");
        String codigoPeriodo = vista.leerTexto("Código del período");
        vista.mostrarMatriculas(sistema.listarMatriculasPorPeriodo(codigoPeriodo));
    }

    private void verHistorialAlumno() {
        vista.mostrarTitulo("HISTORIAL DEL ALUMNO");
        String codigoAlumno = vista.leerTexto("Código del alumno");
        Alumno alumno = sistema.buscarAlumno(codigoAlumno);
        List<Matricula> historial = sistema.historialDeAlumno(codigoAlumno);
        vista.mostrarLinea("Alumno: " + alumno.nombreCompleto() + " - " + alumno.carrera());
        vista.mostrarMatriculas(historial);
    }

    private void verPromedioMatricula() {
        vista.mostrarTitulo("PROMEDIO DE MATRÍCULA");
        int idMatricula = vista.leerEntero("Id de la matrícula");
        vista.mostrarDetallePromedio(sistema.buscarMatricula(idMatricula));
    }
}
