package com.desafio.foro.domain.usuario;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record DatosListadoUser(
        Long id,
        String name,
        String email
) {
    public DatosListadoUser(User user){
        this(
                user.getId(),
                user.getName(),
                user.getEmail()
        );
    }

}
