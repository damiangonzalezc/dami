package service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import model.Recurso;
import repository.RecursoRepository;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
public class RecursoService {

    @Autowired
    private RecursoRepository repository;

    public List<Recurso> listar() {
        return repository.obtenerTodos();
    }

    public Optional<Recurso> buscarPorId(Long id) {
        return repository.obtenerTodos().stream().filter(r -> r.getId().equals(id)).findFirst();
    }

    public Recurso guardar(Recurso r) {
        r.setFechaCreacion(LocalDate.now());
        return repository.agregar(r);
    }

    public Recurso actualizar(Long id, Recurso actualizado) {
        return buscarPorId(id).map(existente -> {
            existente.setNombre(actualizado.getNombre());
            existente.setDisponible(actualizado.getDisponible());
            existente.setResponsable(actualizado.getResponsable());
            existente.setTipo(actualizado.getTipo());
            existente.setCantidad(actualizado.getCantidad());
            return existente;
        }).orElse(null);
    }

    public boolean eliminar(Long id) {
        return repository.eliminar(id);
    }

    public List<Recurso> listarOrdenadosPorCantidad() {
        return repository.obtenerTodos().stream().sorted(Comparator.comparingInt(Recurso::getCantidad).reversed()).toList();
    }

    public List<Recurso> verDisponibles() {
        return repository.obtenerTodos().stream().filter(Recurso::getDisponible).toList();
    }
}
