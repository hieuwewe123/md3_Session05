package org.example.session05.service;

import io.micrometer.common.lang.Nullable;
import lombok.RequiredArgsConstructor;
import org.example.session05.dto.PageResponse;
import org.example.session05.dto.StudentResponse;
import org.example.session05.dto.StudentResponseLite;
import org.example.session05.entity.Student;
import org.example.session05.entity.StudentStatus;
import org.example.session05.dto.StudentMapper;
import org.example.session05.repository.StudentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;

    private static final int MAX_PAGE_SIZE = 100;
    private static final String DEFAULT_SORT_FIELD = "id";
    private static final Set<String> ALLOWED_SORT_FIELDS = Set.of("id", "fullName", "studentCode", "createdAt");


    public PageResponse<StudentResponse> getStudents(
            int page,
            int size,
            @Nullable String sortBy,
            @Nullable String direction,
            @Nullable StudentStatus status,
            @Nullable String keyword) {

        page = Math.max(page, 0);
        size = Math.max(size, 1);
        size = Math.min(size, MAX_PAGE_SIZE);

        String searchKeyword = (keyword == null || keyword.trim().isEmpty()) ? null : keyword.trim();

        Sort sort = Sort.unsorted();
        if (direction != null && !direction.trim().isEmpty()) {
            Sort.Direction dir;
            try {
                dir = Sort.Direction.fromString(direction.toUpperCase());
            } catch (IllegalArgumentException e) {
                dir = Sort.Direction.ASC;
            }

            String sortField = (sortBy == null || sortBy.trim().isEmpty())
                    ? DEFAULT_SORT_FIELD
                    : sortBy.trim();

            if (ALLOWED_SORT_FIELDS.contains(sortField)) {
                sort = Sort.by(dir, sortField);
            }
        }

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Student> studentPage = studentRepository.findByFilters(status, searchKeyword, pageable);

        Page<StudentResponse> dtoPage = studentPage.map(studentMapper::toStudentResponse);

        return PageResponse.<StudentResponse>builder()
                .items(dtoPage.getContent())
                .page(dtoPage.getNumber())
                .size(dtoPage.getSize())
                .totalItems(dtoPage.getTotalElements())
                .totalPages(dtoPage.getTotalPages())
                .isLast(dtoPage.isLast())
                .build();
    }


    public PageResponse<StudentResponseLite> getStudentsLite(
            int page,
            int size,
            @Nullable String sortBy,
            @Nullable String direction,
            @Nullable StudentStatus status,
            @Nullable String keyword) {

        page = Math.max(page, 0);
        size = Math.max(size, 1);
        size = Math.min(size, MAX_PAGE_SIZE);

        String searchKeyword = (keyword == null || keyword.trim().isEmpty()) ? null : keyword.trim();

        Sort sort = Sort.unsorted();
        if (direction != null && !direction.trim().isEmpty()) {
            Sort.Direction dir;
            try {
                dir = Sort.Direction.fromString(direction.toUpperCase());
            } catch (Exception e) {
                dir = Sort.Direction.ASC;
            }

            String sortField = (sortBy == null || sortBy.trim().isEmpty())
                    ? DEFAULT_SORT_FIELD
                    : sortBy.trim();

            if (ALLOWED_SORT_FIELDS.contains(sortField)) {
                sort = Sort.by(dir, sortField);
            }
        }

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<StudentResponseLite> litePage = studentRepository.findLiteByFilters(status, searchKeyword, pageable);

        return PageResponse.<StudentResponseLite>builder()
                .items(litePage.getContent())
                .page(litePage.getNumber())
                .size(litePage.getSize())
                .totalItems(litePage.getTotalElements())
                .totalPages(litePage.getTotalPages())
                .isLast(litePage.isLast())
                .build();
    }
}