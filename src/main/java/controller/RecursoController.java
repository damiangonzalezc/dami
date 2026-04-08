package controller;

import jakarta.validation.Valid;
import model.Recurso;
import service.RecursoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/recursos")
public class RecursoController {

    @Autowired
    private RecursoService service;

    @GetMapping
    public List<Recurso> getAll() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Recurso> getById(@PathVariable Long id) {
        return service.buscarPorId(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Recurso> create(@Valid @RequestBody Recurso r) {
        Recurso nuevo = service.guardar(r);
        return new ResponseEntity<>(nuevo, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Recurso> update(@PathVariable Long id, @Valid @RequestBody Recurso r) {
        Recurso actualizado = service.actualizar(id, r);
        return (actualizado != null) ? ResponseEntity.ok(actualizado) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        return service.eliminar(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

    @GetMapping("/ordenados")
    public List<Recurso> getOrdenados() {
        return service.listarOrdenadosPorCantidad();
    }

    @GetMapping("/disponibles")
    public List<Recurso> getDisponibles() {
        return service.verDisponibles();
    }
}
