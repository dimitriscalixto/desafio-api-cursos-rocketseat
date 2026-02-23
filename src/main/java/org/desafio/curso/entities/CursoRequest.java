package org.desafio.curso.entities;

import com.fasterxml.jackson.annotation.JsonAlias;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CursoRequest {
    @JsonAlias("nome")
    @Size(max = 120, message = "name deve ter no maximo 120 caracteres")
    private String name;

    @Size(max = 120, message = "categoria deve ter no maximo 120 caracteres")
    private String categoria;

}
