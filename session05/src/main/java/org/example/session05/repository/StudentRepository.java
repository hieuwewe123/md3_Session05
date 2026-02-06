package org.example.session05.repository;

import org.example.session05.dto.StudentResponseLite;
import org.example.session05.entity.Student;
import org.example.session05.entity.StudentStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    @Query("""
        SELECT s FROM Student s
        WHERE (:status IS NULL OR s.status = :status)
          AND (:keyword IS NULL 
               OR LOWER(s.fullName) LIKE LOWER(CONCAT('%', :keyword, '%'))
               OR LOWER(s.studentCode) LIKE LOWER(CONCAT('%', :keyword, '%')))
        """)
    Page<Student> findByFilters(
            @Param("status") StudentStatus status,
            @Param("keyword") String keyword,
            Pageable pageable);

    @Query("""
        SELECT new org.example.session05.dto.StudentResponseLite(
            s.id,
            s.studentCode,
            s.fullName,
            s.status
        )
        FROM Student s
        WHERE (:status IS NULL OR s.status = :status)
          AND (:keyword IS NULL 
               OR LOWER(s.fullName) LIKE LOWER(CONCAT('%', :keyword, '%'))
               OR LOWER(s.studentCode) LIKE LOWER(CONCAT('%', :keyword, '%')))
        """)
    Page<StudentResponseLite> findLiteByFilters(
            @Param("status") StudentStatus status,
            @Param("keyword") String keyword,
            Pageable pageable);
}