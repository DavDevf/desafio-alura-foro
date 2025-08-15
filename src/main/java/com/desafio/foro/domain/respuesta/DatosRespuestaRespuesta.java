package com.desafio.foro.domain.respuesta;

public record DatosRespuestaRespuesta(
        Long id,
        String autor,
        String fecha_creacion,
        String mensaje,
        boolean solucion
) {
    public DatosRespuestaRespuesta(Respuesta respuesta){
        this(
                respuesta.getId(),
                respuesta.getAutor().getName(),
                respuesta.getFecha_creacion().toString(),
                respuesta.getMensaje(),
                respuesta.isSolucion()
        );
    }
}
