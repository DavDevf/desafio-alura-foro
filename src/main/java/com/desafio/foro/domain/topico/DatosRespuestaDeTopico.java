package com.desafio.foro.domain.topico;

import java.util.List;

public record DatosRespuestaDeTopico(
        Long id,
        String titulo,
        String mensaje,
        String autor,
        String curso,
        List<DatosRespuestasPorTopico> respuestas
) {
}
