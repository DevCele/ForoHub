package com.alura.forohub.domain.topic;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

public interface TopicRepository extends JpaRepository<Topic, Long> {

    boolean existsByTitleAndMessage(String title, String message);

    @Query("""
        SELECT t FROM Topic t
        WHERE (:course IS NULL OR LOWER(t.course.name) LIKE LOWER(CONCAT('%', :course, '%')))
          AND (:year IS NULL OR FUNCTION('YEAR', t.createdAt) = :year)
    """)
    Page<Topic> searchByCourseAndYear(@Param("course") String course,
                                      @Param("year") Integer year,
                                      Pageable pageable);
}
