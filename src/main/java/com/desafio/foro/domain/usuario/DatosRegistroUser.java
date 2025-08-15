package com.desafio.foro.domain.usuario;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record DatosRegistroUser(
        @NotBlank String name,
        @NotBlank @Email String email,
        @NotBlank String password
) {
}
