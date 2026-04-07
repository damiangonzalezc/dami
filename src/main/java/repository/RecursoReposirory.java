package repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import model.Recurso;

@Repository
public class RecursoReposirory {
    
    List<Recurso> lista = new ArrayList<>();

    public List<Recurso> obtenerTodos(){
        return lista;
    }

    public void agregar(Recurso r){
        lista.add(r);
    }
}
