package com.alura.forohub.dto.topic;

import jakarta.validation.constraints.NotBlank;

public record TopicUpdateRequest(
        @NotBlank String title,
        @NotBlank String message,
        @NotBlank String courseName
) {}
