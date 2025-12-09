package com.sena.clara.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data 
//encapsulan datos para enviar/recibir entre cliente y servidor o capas internas
// evita exponer entidades directamente 
// ej: UserDTO con campos como name, email y sin IDs sensibles
public class UsuarioRequestDTO {
    @Size(min = 3, max = 30)
    private String nombre;

    @Min(18)
    @Max(100)
    private Integer edad;

    @Email
    private String correo;
}