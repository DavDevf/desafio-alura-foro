package com.desafio.foro.controller;


import com.desafio.foro.domain.curso.*;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/cursos")
public class CursoController {

    @Autowired
    private CursoRepository repo;

    @PostMapping
    public ResponseEntity<DatosRespuestaCurso> registrar(
            @RequestBody @Valid
            DatosRegistroCurso datosCurso,
            UriComponentsBuilder uriComponentsBuilder
    ){
        Curso curso = repo.save(new Curso(datosCurso));
        DatosRespuestaCurso respuestaCurso = new DatosRespuestaCurso(
                curso.getNombre(),
                curso.getCategoria()
        );

        URI uri = uriComponentsBuilder.path("/cursos/{id}").buildAndExpand(curso.getId()).toUri();
        return ResponseEntity.created(uri).body(respuestaCurso);
    }

    @GetMapping
    public ResponseEntity<Page<DatosListadoCurso>> listadoCurso(@PageableDefault(size = 5) Pageable paginacion ){

        return ResponseEntity.ok(repo.findAll(paginacion).map(DatosListadoCurso::new));
    }




}
