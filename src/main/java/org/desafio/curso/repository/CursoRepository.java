package org.desafio.curso.repository;

import org.desafio.curso.entities.Curso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface CursoRepository extends JpaRepository<Curso, UUID> {

    List<Curso> findAllByName(String name);

    List<Curso> findAllByCategoria(String categoria);
    List<Curso> findAllByNameAndCategoria(String name, String categoria);

}
