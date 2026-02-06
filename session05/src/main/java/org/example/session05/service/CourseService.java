package org.example.session05.service;

import io.micrometer.common.lang.Nullable;
import lombok.RequiredArgsConstructor;
import org.example.session05.dto.CourseResponse;
import org.example.session05.dto.PageResponse;
import org.example.session05.entity.Course;
import org.example.session05.entity.CourseStatus;
import org.example.session05.mapper.CourseMapper;
import org.example.session05.repository.CourseRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;
    private final CourseMapper courseMapper;

    private static final int MAX_SIZE = 100;
    private static final String DEFAULT_SORT_FIELD = "id";
    private static final Set<String> ALLOWED_SORT_FIELDS = Set.of("id", "title", "price", "createdAt");

    public PageResponse<CourseResponse> getCourses(
            int page,
            int size,
            @Nullable String sortBy,
            @Nullable String direction,
            @Nullable CourseStatus status,
            @Nullable String keyword) {

        page = Math.max(page, 0);
        size = Math.max(size, 1);
        size = Math.min(size, MAX_SIZE);

        String searchKeyword = (keyword == null || keyword.trim().isEmpty()) ? null : keyword.trim();

        Sort sort = Sort.unsorted();
        if (direction != null && !direction.trim().isEmpty()) {
            Sort.Direction dir;
            try {
                dir = Sort.Direction.fromString(direction.toUpperCase());
            } catch (IllegalArgumentException e) {
                dir = Sort.Direction.DESC; // fallback
            }

            String sortField = (sortBy == null || sortBy.trim().isEmpty())
                    ? DEFAULT_SORT_FIELD
                    : sortBy.trim();

            if (ALLOWED_SORT_FIELDS.contains(sortField)) {
                sort = Sort.by(dir, sortField);
            }
        }

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Course> coursePage = courseRepository.findByFilters(status, searchKeyword, pageable);

        Page<CourseResponse> dtoPage = coursePage.map(courseMapper::toCourseResponse);

        return PageResponse.<CourseResponse>builder()
                .items(dtoPage.getContent())
                .page(dtoPage.getNumber())
                .size(dtoPage.getSize())
                .totalItems(dtoPage.getTotalElements())
                .totalPages(dtoPage.getTotalPages())
                .isLast(dtoPage.isLast())
                .build();
    }
}