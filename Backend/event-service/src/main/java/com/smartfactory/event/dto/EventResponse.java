package com.smartfactory.event.dto;

import java.time.LocalDateTime;

public record EventResponse(
        Long id,
        Long machineId,
        String type,
        Double value,
        String unit,
        LocalDateTime measuredAt
) {
}