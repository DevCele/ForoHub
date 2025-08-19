package com.alura.forohub.dto.topic;

import jakarta.validation.constraints.NotBlank;

public record TopicRequest(
        @NotBlank String title,
        @NotBlank String message,
        @NotBlank String authorUsername,
        @NotBlank String courseName
) {}
