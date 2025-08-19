package com.alura.forohub.web;

import com.alura.forohub.dto.topic.*;
import com.alura.forohub.service.TopicService;
import jakarta.validation.Valid;
import org.springframework.data.domain.*;
import org.springframework.data.web.PageableDefault;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/topicos")
public class TopicController {

    private final TopicService service;

    public TopicController(TopicService service) {
        this.service = service;
    }

    @PostMapping
    @Transactional
    public TopicResponse create(@Valid @RequestBody TopicRequest req) {
        return service.create(req);
    }

    @GetMapping
    public Page<TopicResponse> list(
            @RequestParam(required = false) String course,
            @RequestParam(required = false) Integer year,
            @PageableDefault(size = 10, sort = "createdAt", direction = Sort.Direction.ASC) Pageable pageable
    ) {
        return service.list(course, year, pageable);
    }

    @GetMapping("/{id}")
    public TopicResponse detail(@PathVariable Long id) {
        return service.detail(id);
    }

    @PutMapping("/{id}")
    @Transactional
    public TopicResponse update(@PathVariable Long id, @Valid @RequestBody TopicUpdateRequest req) {
        return service.update(id, req);
    }

    @DeleteMapping("/{id}")
    @Transactional
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
