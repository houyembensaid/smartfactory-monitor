package com.smartfactory.event.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public record EventRequest(
        @NotNull(message = "machineId est obligatoire")
        Long machineId,

        @NotBlank(message = "type est obligatoire")
        @Size(max = 50, message = "type: 50 caracteres maximum")
        String type,

        @NotNull(message = "value est obligatoire")
        Double value,

        @Size(max = 20, message = "unit: 20 caracteres maximum")
        String unit,

        // Optionnel : si absent, on prend la date du serveur
        LocalDateTime measuredAt
) {
}