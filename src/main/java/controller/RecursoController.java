package controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import model.Recurso;
import service.RecursoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("/recurso/v1/recursos")
public class RecursoController {
    
    @Autowired
    private RecursoService service;

    @GetMapping
    public List<Recurso> getAll(){
        return service.listar();
    }
    
    @PostMapping
    public String create(@RequestBody Recurso r) {
        service.guardar(r);
        return "Regucurso guardao";
    }

    @GetMapping("disponible")
    public List<Recurso> getDisponibles(){
        return service.verDisponibles();
    }
    
    
    

}
