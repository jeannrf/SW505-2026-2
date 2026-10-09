package pe.uni.controlador;

import java.util.Arrays;
import java.util.Optional;

/**
 * Opciones del menú principal, con su número y texto.
 */
public enum OpcionMenu {
    REGISTRAR_ALUMNO(1, "Registrar alumno"),
    REGISTRAR_DOCENTE(2, "Registrar docente"),
    REGISTRAR_CURSO(3, "Registrar curso"),
    REGISTRAR_PERIODO(4, "Registrar período"),
    MATRICULAR_ALUMNO(5, "Matricular alumno"),
    REGISTRAR_NOTA(6, "Registrar nota"),
    LISTAR_ALUMNOS(7, "Listar alumnos"),
    LISTAR_DOCENTES(8, "Listar docentes"),
    LISTAR_CURSOS(9, "Listar cursos"),
    LISTAR_MATRICULAS_POR_PERIODO(10, "Listar matrículas por período"),
    VER_HISTORIAL_ALUMNO(11, "Ver historial de un alumno"),
    VER_PROMEDIO_MATRICULA(12, "Ver promedio de una matrícula"),
    SALIR(0, "Salir");

    private final int numero;
    private final String texto;

    OpcionMenu(int numero, String texto) {
        this.numero = numero;
        this.texto = texto;
    }

    public int numero() {
        return numero;
    }

    public String texto() {
        return texto;
    }

    public static Optional<OpcionMenu> desdeNumero(int numero) {
        return Arrays.stream(values())
                .filter(opcion -> opcion.numero == numero)
                .findFirst();
    }
}
