package repository;

import org.springframework.stereotype.Repository;
import model.Recurso;
import java.util.ArrayList;
import java.util.List;

@Repository
public class RecursoRepository {

    private final List<Recurso> lista = new ArrayList<>();
    private Long currentId = 1L; 

    public List<Recurso> obtenerTodos() {
        return lista;
    }

    public Recurso agregar(Recurso r) {
        r.setId(currentId++);
        lista.add(r);
        return r;
    }

    public boolean eliminar(Long id) {
        return lista.removeIf(r -> r.getId().equals(id));
    }
}