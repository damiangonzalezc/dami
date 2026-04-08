package model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Recurso {

    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    @NotNull(message = "La disponibilidad debe estar definida")
    private Boolean disponible;

    private String responsable;
    private LocalDate fechaCreacion;

    @NotBlank(message = "El tipo es obligatorio")
    private String tipo;

    @Min(value = 0, message = "La cantidad no puede ser negativa")
    private Integer cantidad;
}
