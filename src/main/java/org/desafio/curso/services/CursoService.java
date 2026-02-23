package org.desafio.curso.services;

import lombok.RequiredArgsConstructor;
import org.desafio.curso.entities.Curso;
import org.desafio.curso.entities.CursoCreateRequest;
import org.desafio.curso.entities.CursoRequest;
import org.desafio.curso.exceptions.CursoNotFound;
import org.desafio.curso.repository.CursoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CursoService {

    private final CursoRepository cursoRepository;

    public Curso createCurso(CursoCreateRequest curso) {
        var cursoCriado = Curso.builder()
                .active(true)
                .name(curso.getName().trim())
                .categoria(curso.getCategoria().trim())
                .build();

        return cursoRepository.save(cursoCriado);
    }

    public List<Curso> findCourses(String name, String categoria) {
        boolean hasName = name != null && !name.isBlank();
        boolean hasCategoria = categoria != null && !categoria.isBlank();

        if (hasName && hasCategoria) {
            return cursoRepository.findAllByNameAndCategoria(name.trim(), categoria.trim());
        }
        if (hasName) {
            return cursoRepository.findAllByName(name.trim());
        }
        if (hasCategoria) {
            return cursoRepository.findAllByCategoria(categoria.trim());
        }
        return cursoRepository.findAll();
    }

    public Curso update(UUID id, CursoRequest curso) {
        var cursoEncontrado = cursoRepository.findById(id)
                .orElseThrow(() -> new CursoNotFound("Curso não encontrado"));

        if (curso.getCategoria() != null && !curso.getCategoria().isBlank()) {
            cursoEncontrado.setCategoria(curso.getCategoria().trim());
        }

        if (curso.getName() != null && !curso.getName().isBlank()) {
            cursoEncontrado.setName(curso.getName().trim());
        }

        return cursoRepository.save(cursoEncontrado);
    }

    public void delete(UUID id) {
        var cursoEncontrado = cursoRepository.findById(id)
                .orElseThrow(() -> new CursoNotFound("Curso não encontrado"));

        cursoRepository.delete(cursoEncontrado);
    }

    public void active(UUID id) {
        var cursoEncontrado = cursoRepository.findById(id)
                .orElseThrow(() -> new CursoNotFound("Curso não encontrado"));
        if (cursoEncontrado.getActive() == true) {
            cursoEncontrado.setActive(false);
        } else {
            cursoEncontrado.setActive(true);
        }
        cursoRepository.save(cursoEncontrado);
    }
}
