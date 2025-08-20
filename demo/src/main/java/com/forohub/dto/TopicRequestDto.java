package com.forohub.dto;

import jakarta.validation.constraints.NotBlank;

public record TopicRequestDto(
    @NotBlank String title,
    @NotBlank String message,
    @NotBlank String author,
    @NotBlank String course
) {}