package com.desafio.foro.controller;

import com.desafio.foro.domain.respuesta.DatosRegistroRespuesta;
import com.desafio.foro.domain.respuesta.DatosRespuestaRespuesta;
import com.desafio.foro.domain.respuesta.Respuesta;
import com.desafio.foro.domain.respuesta.RespuestaRepository;
import com.desafio.foro.domain.topico.Topico;
import com.desafio.foro.domain.topico.TopicoRepository;
import com.desafio.foro.domain.usuario.User;
import com.desafio.foro.domain.usuario.UserRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/respuestas")
public class RespuestaController {

    @Autowired
    private RespuestaRepository respuestaRepository;

    @Autowired
    private TopicoRepository topicoRepository;

    @Autowired
    private UserRepository userRepository;

    @PostMapping
    public ResponseEntity<DatosRespuestaRespuesta> registroRespuesta(@RequestBody @Valid
                                                                     DatosRegistroRespuesta datosRegistroRespuesta,
                                                                     UriComponentsBuilder uriComponentsBuilder){
        User autor = userRepository.findById(datosRegistroRespuesta.autor_id()).orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        Topico topico = topicoRepository.findById(datosRegistroRespuesta.topico_id()).orElseThrow(() -> new RuntimeException("Topico no encontrado"));
        Respuesta respuesta = respuestaRepository.save(new Respuesta(
                datosRegistroRespuesta.mensaje(),
                topico,
                autor));
        DatosRespuestaRespuesta datosRespuestaRespuesta = new DatosRespuestaRespuesta(
                respuesta.getId(),
                respuesta.getAutor().getName(),
                respuesta.getFecha_creacion().toString(),
                respuesta.getMensaje(),
                respuesta.isSolucion());
        URI url = uriComponentsBuilder.path("/respuestas/{id}").buildAndExpand(respuesta.getId()).toUri();
        return ResponseEntity.created(url).body(datosRespuestaRespuesta);
    }
}
