package org.example.session05.repository;

import org.example.session05.entity.Course;
import org.example.session05.entity.CourseStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {

    @Query("""
        SELECT c FROM Course c
        WHERE (:status IS NULL OR c.status = :status)
          AND (:keyword IS NULL OR LOWER(c.title) LIKE LOWER(CONCAT('%', :keyword, '%')))
        """)
    Page<Course> findByFilters(
            @Param("status") CourseStatus status,
            @Param("keyword") String keyword,
            Pageable pageable);
}