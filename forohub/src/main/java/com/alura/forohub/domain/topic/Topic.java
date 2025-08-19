package com.alura.forohub.domain.topic;

import com.alura.forohub.domain.course.Course;
import com.alura.forohub.domain.user.User;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(
        name = "topics",
        uniqueConstraints = @UniqueConstraint(name = "uq_topics_title_message", columnNames = {"title","message"})
)
public class Topic {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String title;

    @Lob @Column(nullable = false)
    private String message;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Enumerated(EnumType.STRING) @Column(nullable = false)
    private TopicStatus status;

    @ManyToOne(optional = false) @JoinColumn(name = "author_id")
    private User author;

    @ManyToOne(optional = false) @JoinColumn(name = "course_id")
    private Course course;

    @PrePersist
    void prePersist() {
        if (createdAt == null) createdAt = LocalDateTime.now();
        if (status == null) status = TopicStatus.OPEN;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getMessage() { return message; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public TopicStatus getStatus() { return status; }
    public User getAuthor() { return author; }
    public Course getCourse() { return course; }

    public void setId(Long id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setMessage(String message) { this.message = message; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public void setStatus(TopicStatus status) { this.status = status; }
    public void setAuthor(User author) { this.author = author; }
    public void setCourse(Course course) { this.course = course; }
}
