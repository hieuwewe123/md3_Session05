package org.example.session05.controller;

import lombok.RequiredArgsConstructor;
import org.example.session05.dto.ApiResponse;
import org.example.session05.dto.CourseResponse;
import org.example.session05.dto.PageResponse;
import org.example.session05.entity.CourseStatus;
import org.example.session05.service.CourseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    @GetMapping("/courses")
    public ResponseEntity<ApiResponse<PageResponse<CourseResponse>>> getCourses(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String sortBy,
            @RequestParam(required = false) String direction,
            @RequestParam(required = false) CourseStatus status,
            @RequestParam(required = false) String keyword) {

        PageResponse<CourseResponse> pagedResponse = courseService.getCourses(
                page, size, sortBy, direction, status, keyword);

        return ResponseEntity.ok(ApiResponse.success(pagedResponse));
    }
}