package model;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Recurso {
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    @NotNull(message = "La disponibilidad debe esta definida")
    private boolean disponible;

    private String responsable;
    private LocalDate fechaCreacion;
    private String tipo;
    private Integer cantidad;

    public Recurso(Long id, String mombre, String tipo, Integer cantidad){
        this.id = id;
        this.nombre = mombre;
        this.tipo = tipo;
        this.cantidad = cantidad;
    }

    public Long getId(){
        return  id;
    }

    public void setId(Long id){
        this.id = id;
    }

    public String getNombre(){
        return nombre;
    }

    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public String getTipo(){
        return tipo;
    }

    public void setTipo(String tipo){
        this.tipo = tipo;
    }

    public Integer getCantidad(){
        return cantidad;
    }

    public void setCantidad(){
        this.cantidad = cantidad;
    }


}
