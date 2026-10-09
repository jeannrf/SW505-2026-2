package pe.uni.repositorio;

import java.util.List;
import java.util.Optional;

/**
 * Contrato genérico de almacenamiento (patrón Repository).
 *
 * @param <T>  tipo de entidad
 * @param <ID> tipo de su identificador
 */
public interface Repositorio<T, ID> {

    void guardar(T entidad);

    Optional<T> buscarPorId(ID id);

    boolean existe(ID id);

    List<T> listarTodos();
}
