
package massaad.michel;

import java.util.List;
import java.util.function.Predicate;

/**
 *
 * @author miche
 * @param <T>
 */
public interface Manipulable<T> {
    boolean agregar(T item);
    boolean eliminar(T item);
    List<T> obtenerTodos();
    List<T> filtrar(Predicate<T> filtro);
}
