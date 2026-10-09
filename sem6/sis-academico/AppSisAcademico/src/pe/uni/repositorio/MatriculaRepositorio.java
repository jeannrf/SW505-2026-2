package pe.uni.repositorio;

import java.util.List;
import pe.uni.dominio.Matricula;

/**
 * Repositorio de matrículas: además del CRUD genérico, genera ids y ofrece búsquedas propias.
 */
public class MatriculaRepositorio extends RepositorioEnMemoria<Matricula, Integer> {

    private int ultimoId = 0;

    public MatriculaRepositorio() {
        super(Matricula::id, "matrícula");
    }

    public int siguienteId() {
        ultimoId++;
        return ultimoId;
    }

    public List<Matricula> listarPorPeriodo(String codigoPeriodo) {
        return listarTodos().stream()
                .filter(m -> m.esDelPeriodo(codigoPeriodo))
                .toList();
    }

    public List<Matricula> listarPorAlumno(String codigoAlumno) {
        return listarTodos().stream()
                .filter(m -> m.perteneceAlAlumno(codigoAlumno))
                .toList();
    }

    public boolean existeActiva(String codigoAlumno, String codigoCurso, String codigoPeriodo) {
        return listarTodos().stream()
                .anyMatch(m -> m.estaActiva() && m.esEquivalente(codigoAlumno, codigoCurso, codigoPeriodo));
    }
}
