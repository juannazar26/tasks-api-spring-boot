package com.juan.tasksapi.dto;

import jakarta.validation.constraints.NotBlank;

public record TaskRequest(
        @NotBlank(message = "El título no puede estar vacío")
        String titulo,
        boolean completada) {
}