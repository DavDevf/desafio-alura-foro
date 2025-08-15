package com.desafio.foro.domain.usuario;

import jakarta.validation.constraints.Email;

public record DatosAuthenticationUser(
        @Email String email,
        String password
) {
}
