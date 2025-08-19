package com.alura.forohub.service;

import com.alura.forohub.domain.course.Course;
import com.alura.forohub.domain.course.CourseRepository;
import com.alura.forohub.domain.topic.*;
import com.alura.forohub.domain.user.User;
import com.alura.forohub.domain.user.UserRepository;
import com.alura.forohub.dto.topic.*;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class TopicService {

    private final TopicRepository topicRepository;
    private final UserRepository userRepository;
    private final CourseRepository courseRepository;

    public TopicService(TopicRepository topicRepository, UserRepository userRepository, CourseRepository courseRepository) {
        this.topicRepository = topicRepository;
        this.userRepository = userRepository;
        this.courseRepository = courseRepository;
    }

    @Transactional
    public TopicResponse create(TopicRequest req) {
        if (topicRepository.existsByTitleAndMessage(req.title(), req.message())) {
            throw new IllegalArgumentException("Tópico duplicado (título y mensaje ya existen).");
        }
        User author = userRepository.findByUsername(req.authorUsername())
                .orElseThrow(() -> new EntityNotFoundException("Autor no encontrado"));

        Course course = courseRepository.findByNameIgnoreCase(req.courseName())
                .orElseGet(() -> {
                    Course c = new Course();
                    c.setName(req.courseName());
                    return courseRepository.save(c);
                });

        Topic t = new Topic();
        t.setTitle(req.title());
        t.setMessage(req.message());
        t.setAuthor(author);
        t.setCourse(course);
        t.setStatus(TopicStatus.OPEN);

        return TopicResponse.from(topicRepository.save(t));
    }

    public Page<TopicResponse> list(String course, Integer year, Pageable pageable) {
        return topicRepository.searchByCourseAndYear(course, year, pageable).map(TopicResponse::from);
    }

    public TopicResponse detail(Long id) {
        Topic t = topicRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Tópico no encontrado"));
        return TopicResponse.from(t);
    }

    @Transactional
    public TopicResponse update(Long id, TopicUpdateRequest req) {
        Topic t = topicRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Tópico no encontrado"));
        // regla duplicados solo si cambian título o mensaje
        if (!t.getTitle().equals(req.title()) || !t.getMessage().equals(req.message())) {
            if (topicRepository.existsByTitleAndMessage(req.title(), req.message())) {
                throw new IllegalArgumentException("Tópico duplicado (título y mensaje ya existen).");
            }
        }
        t.setTitle(req.title());
        t.setMessage(req.message());

        Course course = courseRepository.findByNameIgnoreCase(req.courseName())
                .orElseGet(() -> {
                    Course c = new Course();
                    c.setName(req.courseName());
                    return courseRepository.save(c);
                });
        t.setCourse(course);

        return TopicResponse.from(t);
    }

    @Transactional
    public void delete(Long id) {
        if (!topicRepository.existsById(id)) {
            throw new EntityNotFoundException("Tópico no encontrado");
        }
        topicRepository.deleteById(id);
    }
}
