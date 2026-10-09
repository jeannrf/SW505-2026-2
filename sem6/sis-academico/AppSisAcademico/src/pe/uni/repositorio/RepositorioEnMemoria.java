package pe.uni.repositorio;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import pe.uni.excepciones.ValidacionException;

/**
 * Implementación genérica en memoria. Conserva el orden de inserción.
 *
 * @param <T>  tipo de entidad
 * @param <ID> tipo de su identificador
 */
public class RepositorioEnMemoria<T, ID> implements Repositorio<T, ID> {

    private final Map<ID, T> datos = new LinkedHashMap<>();
    private final Function<T, ID> extractorId;
    private final String nombreEntidad;

    public RepositorioEnMemoria(Function<T, ID> extractorId, String nombreEntidad) {
        this.extractorId = extractorId;
        this.nombreEntidad = nombreEntidad;
    }

    @Override
    public void guardar(T entidad) {
        ID id = extractorId.apply(entidad);
        if (datos.containsKey(id)) {
            throw new ValidacionException("Ya existe un(a) " + nombreEntidad + " con código " + id);
        }
        datos.put(id, entidad);
    }

    @Override
    public Optional<T> buscarPorId(ID id) {
        return Optional.ofNullable(datos.get(id));
    }

    @Override
    public boolean existe(ID id) {
        return datos.containsKey(id);
    }

    @Override
    public List<T> listarTodos() {
        return List.copyOf(datos.values());
    }
}
