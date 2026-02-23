package org.desafio.curso.entities;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CursoCreateRequest {
    @NotBlank(message = "name e obrigatorio")
    @Size(max = 120, message = "name deve ter no maximo 120 caracteres")
    private String name;

    @NotBlank(message = "categoria e obrigatoria")
    @Size(max = 120, message = "categoria deve ter no maximo 120 caracteres")
    private String categoria;
}
