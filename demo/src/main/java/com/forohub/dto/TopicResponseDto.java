package com.forohub.dto;

import java.time.LocalDateTime;

public record TopicResponseDto(
    Long id,
    String title,
    String message,
    LocalDateTime createdAt,  // Ahora con import correcto
    String status,
    String author,
    String course
) {}