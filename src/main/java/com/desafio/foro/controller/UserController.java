package com.desafio.foro.controller;

import com.desafio.foro.domain.usuario.*;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/usuarios")
public class UserController {

    @Autowired
    private UserRepository repo;

    @Autowired
    private BCryptPasswordEncoder passEncoder;

    @PostMapping
    public ResponseEntity<DatosRespuestaUser> registrarUsuario(@RequestBody @Valid
                                                                      DatosRegistroUser datosRegistroUser,
                                                               UriComponentsBuilder uriComponentsBuilder){
        String contrasenaCodificada= passEncoder.encode(datosRegistroUser.password());
        User user = repo.save(new User(
                datosRegistroUser.name(),
                datosRegistroUser.email(),
                contrasenaCodificada));
        DatosRespuestaUser dastosRespuestaUsuario = new DatosRespuestaUser(
                user.getName(), user.getEmail()
        );
        URI url = uriComponentsBuilder.path("/usuarios/{id}").buildAndExpand(user.getId()).toUri();
        return ResponseEntity.created(url).body(dastosRespuestaUsuario);
    }

    @GetMapping
    public ResponseEntity<Page<DatosListadoUser>> listadoUsuarios(@PageableDefault(size = 5) Pageable paginacion){
        return ResponseEntity.ok(repo.findAll(paginacion).map(DatosListadoUser::new));
    }

}
