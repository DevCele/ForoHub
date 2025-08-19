package com.alura.forohub.dto.topic;

import com.alura.forohub.domain.topic.Topic;

import java.time.LocalDateTime;

public record TopicResponse(
        Long id,
        String title,
        String message,
        LocalDateTime createdAt,
        String status,
        String author,
        String course
) {
    public static TopicResponse from(Topic t) {
        return new TopicResponse(
                t.getId(), t.getTitle(), t.getMessage(), t.getCreatedAt(),
                t.getStatus().name(),
                t.getAuthor().getUsername(),
                t.getCourse().getName()
        );
    }
}
