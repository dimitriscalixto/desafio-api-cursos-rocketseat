package org.desafio.curso.exceptions;

import java.time.LocalDateTime;
import java.util.Map;

public record ApiErrorResponse(
        int status,
        String message
) {
}
