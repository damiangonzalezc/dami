package service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import model.Recurso;
import repository.RecursoReposirory;

@Service
public class RecursoService {

    @Autowired
    public RecursoService recursoService;

    public List<Recurso> listar() {
        return recursoService.obtenerTodos();
    }

    private List<Recurso> obtenerTodos() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'obtenerTodos'");
    }

    public void guardar(Recurso r) {
        recursoService.agregar(r);
    }

    private void agregar(Recurso r) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'agregar'");
    }

    public List<Recurso> verDisponibles() {
        return recursoService.obtenerTodos().stream().filter(r -> r.getCantidad() > 0).toList();
    }

}
