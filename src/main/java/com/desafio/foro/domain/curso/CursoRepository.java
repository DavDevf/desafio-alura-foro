package com.desafio.foro.domain.curso;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;




public interface CursoRepository extends JpaRepository<Curso, Long> {

    Curso findByNombre(String curso);

    Page<Curso> findAll(Pageable paginacion);

}
