package org.desafio.curso.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.desafio.curso.entities.Curso;
import org.desafio.curso.entities.CursoCreateRequest;
import org.desafio.curso.entities.CursoRequest;
import org.desafio.curso.services.CursoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/cursos")
@RequiredArgsConstructor
public class CursoController {

    private final CursoService cursoService;

    @PostMapping
    public ResponseEntity<Curso> create(@Valid @RequestBody CursoCreateRequest curso) {
        var cursoCriado = cursoService.createCurso(curso);
        return ResponseEntity.status(HttpStatus.CREATED).body(cursoCriado);
    }

    @GetMapping
    public ResponseEntity<List<Curso>> findCourses(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String categoria
    ) {
        var cursos = cursoService.findCourses(name, categoria);
        return ResponseEntity.ok(cursos);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Curso> update(@PathVariable UUID id, @Valid @RequestBody CursoRequest curso) {
        return ResponseEntity.ok(cursoService.update(id, curso));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        cursoService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/active")
    public ResponseEntity<Object> active(@PathVariable UUID id) {
        cursoService.active(id);
        return ResponseEntity.ok().body("Status do curso alterado com sucesso");


    }
}
